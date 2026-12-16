import com.comsol.model.*;
import com.comsol.model.util.*;
import java.io.*;

public class RunStudyB_CRateAndVelocity {
    static final String BASE = "/Users/nileshkumarrajwade/Desktop/COMSOL_Project/3x3_BTMS_Complete_Project";
    static final String MPH = BASE + "/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph";

    static void exportPlot(Model model, String pgTag, String outPath, int w, int h) {
        String tag = "exp_" + pgTag + "_" + System.currentTimeMillis()%10000;
        var exp = model.result().export().create(tag, "Image");
        exp.set("sourceobject", pgTag);
        exp.set("filename", outPath);
        exp.set("size", "manualweb");
        exp.set("unit", "px");
        exp.set("lockratio", "off");
        exp.set("width", w);
        exp.set("height", h);
        exp.set("resolution", 180);
        exp.set("fontsize", 11);
        exp.set("zoomextents", "on");
        exp.set("antialias", "on");
        exp.set("title3d", "off");
        exp.set("legend3d", "on");
        exp.set("axisorientation", "on");
        exp.run();
        System.out.println("Exported: " + outPath);
    }

    public static void main(String[] args) throws Exception {
        ModelUtil.initStandalone(false);
        Model model = ModelUtil.load("Model", MPH);

        var mvT = model.result().numerical().create("b_mv_T", "MaxVolume");
        mvT.set("data", "dset1"); mvT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mvT.set("expr", "T");

        var mnT = model.result().numerical().create("b_mn_T", "MinVolume");
        mnT.set("data", "dset1"); mnT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mnT.set("expr", "T");

        var avT = model.result().numerical().create("b_av_T", "AvVolume");
        avT.set("data", "dset1"); avT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); avT.set("expr", "T");

        var pin = model.result().numerical().create("b_av_pin", "AvSurface");
        pin.set("data", "dset1"); pin.selection().set(new int[]{1}); pin.set("expr", "p");

        var pout = model.result().numerical().create("b_av_pout", "AvSurface");
        pout.set("data", "dset1"); pout.selection().set(new int[]{60}); pout.set("expr", "p");

        var tout = model.result().numerical().create("b_av_tout", "AvSurface");
        tout.set("data", "dset1"); tout.selection().set(new int[]{60}); tout.set("expr", "T");

        var mvu = model.result().numerical().create("b_mv_u", "MaxVolume");
        mvu.set("data", "dset1"); mvu.selection().set(new int[]{1}); mvu.set("expr", "spf.U");

        // === STUDY B1: C-RATE SWEEP (spf solved once, only t1 re-solved!) ===
        double[] crates = {0.5, 1.0, 2.0, 3.0, 4.0, 7.5};
        double[] currents = {1.5, 3.0, 6.0, 9.0, 12.0, 22.5};
        double vCell = Math.PI * 0.009 * 0.009 * 0.065;
        double rInt = 0.02;

        // Run full std1 at i=0 (solves flow once), then runFrom("st2") for subsequent C-rates
        model.param().set("v_in", "0.1 [m/s]");
        model.study("std1").feature("stat").active(true);
        model.study("std1").feature("time").active(true);

        System.out.println("@@CSV|crate_header|c_rate,I_app_A,P_loss_W_per_cell,Q_vol_W_m3,Tmax_1500s_K,Tmin_1500s_K,Tavg_1500s_K,DeltaT_1500s_K,Tmax_1800s_K,Tmin_1800s_K,DeltaT_1800s_K,Tair_out_1500s_K");
        for (int i = 0; i < crates.length; i++) {
            double I = currents[i];
            model.param().set("I_app", String.format("%.2f [A]", I));
            if (i == 0) {
                model.study("std1").run();
            } else {
                model.sol("sol1").runFrom("st2");
            }
            double[] vx = mvT.getReal()[0];
            double[] vn = mnT.getReal()[0];
            double[] va = avT.getReal()[0];
            double[] to = tout.getReal()[0];
            double ploss = I * I * rInt;
            double qvol = ploss / vCell;
            System.out.printf("@@CSV|crate|%.1f,%.2f,%.4f,%.1f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f%n",
                crates[i], I, ploss, qvol, vx[50], vn[50], va[50], vx[50]-vn[50], vx[60], vn[60], vx[60]-vn[60], to[50]);
            System.out.flush();

            // Export Fig03 at 1C (I_app = 3 A)
            if (Math.abs(crates[i] - 1.0) < 1e-6) {
                var pg1c = model.result().create("pg_1c", "PlotGroup3D");
                pg1c.set("data", "dset1");
                pg1c.set("solnum", "51");
                var v1c = pg1c.create("vol1c", "Volume");
                v1c.create("sel1", "Selection").selection().set(new int[]{2,3,4,5,6,7,8,9,10});
                v1c.set("expr", "T");
                v1c.set("colortable", "Rainbow");
                exportPlot(model, "pg_1c", BASE + "/03_Figures_and_Plots/Fig03_COMSOL_1C_Temp_Contours_1500s.png", 1600, 1100);
            }
        }

        // === STUDY B2: COOLANT VELOCITY SWEEP (at 2C baseline I_app = 6 A) ===
        model.param().set("I_app", "6 [A]");
        model.study("std1").feature("stat").active(true);
        model.study("std1").feature("time").active(true);

        double[] vels = {0.05, 0.10, 0.20, 0.30, 0.40, 0.50, 0.75, 1.00};
        double aInlet = 0.064 * 0.065; // W_duct * H_duct (64 mm x 65 mm)
        double dCell = 0.018;
        double nuAir = 1.56e-5; // at ~298 K

        System.out.println("@@CSV|velocity_header|v_in_m_s,Re_D,Umax_m_s,DeltaP_Pa,Vdot_m3_s,W_pump_mW,Tmax_1500s_K,Tmin_1500s_K,Tavg_1500s_K,DeltaT_1500s_K,Tmax_1800s_K,DeltaT_1800s_K,Tair_out_1500s_K,solve_time_s");
        for (int i = 0; i < vels.length; i++) {
            double v = vels[i];
            model.param().set("v_in", String.format("%.3f [m/s]", v));
            long t0 = System.currentTimeMillis();
            try {
                model.study("std1").run();
            } catch (Exception ex) {
                System.out.println("WARN v_in=" + v + " did not converge in steady laminar: " + ex.getMessage());
                continue;
            }
            double dt = (System.currentTimeMillis() - t0) / 1000.0;

            double[] vx = mvT.getReal()[0];
            double[] vn = mnT.getReal()[0];
            double[] va = avT.getReal()[0];
            double[] to = tout.getReal()[0];
            double dp = pin.getReal()[0][50] - pout.getReal()[0][50];
            double umax = mvu.getReal()[0][50];
            double vdot = aInlet * v;
            double wpump_mW = dp * vdot * 1000.0;
            double re = v * dCell / nuAir;

            System.out.printf("@@CSV|velocity|%.3f,%.1f,%.4f,%.5f,%.6f,%.5f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.2f%n",
                v, re, umax, dp, vdot, wpump_mW, vx[50], vn[50], va[50], vx[50]-vn[50], vx[60], vx[60]-vn[60], to[50], dt);
            System.out.flush();
        }
        ModelUtil.disconnect();
    }
}
