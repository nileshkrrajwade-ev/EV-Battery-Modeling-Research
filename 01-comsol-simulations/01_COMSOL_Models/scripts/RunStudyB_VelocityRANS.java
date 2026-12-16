import com.comsol.model.*;
import com.comsol.model.util.*;

public class RunStudyB_VelocityRANS {
    static final String BASE = "/Users/nileshkumarrajwade/Desktop/COMSOL_Project/3x3_BTMS_Complete_Project";
    static final String MPH = BASE + "/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph";

    public static void main(String[] args) throws Exception {
        ModelUtil.initStandalone(false);
        Model model = ModelUtil.load("Model", MPH);

        model.param().set("I_app", "6 [A]");
        // Switch spf to RANS k-epsilon for high-velocity transitional/turbulent wake regime (v_in >= 0.20 m/s)
        model.component("comp1").physics("spf").prop("TurbulenceModelProperty").set("TurbulenceModelType", "RANS");
        model.component("comp1").physics("spf").prop("TurbulenceModelProperty").set("TurbulenceModel", "keps");
        // Remove old solver sequences so COMSOL generates clean RANS solver
        for (String st : model.sol().tags()) {
            model.sol().remove(st);
        }

        double[] vels = {0.20, 0.30, 0.40, 0.50};
        double aInlet = 0.064 * 0.065;
        double dCell = 0.018;
        double nuAir = 1.56e-5;

        System.out.println("@@CSV|velocity_rans_header|v_in_m_s,Re_D,Umax_m_s,DeltaP_Pa,Vdot_m3_s,W_pump_mW,Tmax_1500s_K,Tmin_1500s_K,Tavg_1500s_K,DeltaT_1500s_K,Tmax_1800s_K,DeltaT_1800s_K,Tair_out_1500s_K,solve_time_s");
        for (int i = 0; i < vels.length; i++) {
            double v = vels[i];
            model.param().set("v_in", String.format("%.3f [m/s]", v));
            long t0 = System.currentTimeMillis();
            try {
                model.study("std1").run();
            } catch (Exception ex) {
                System.out.println("WARN RANS v_in=" + v + " failed: " + ex.getMessage());
                continue;
            }
            double dt = (System.currentTimeMillis() - t0) / 1000.0;
            String ds = model.result().dataset().tags()[0];

            var mvT = model.result().numerical().create("vr_mvT"+i, "MaxVolume");
            mvT.set("data", ds); mvT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mvT.set("expr", "T");
            var mnT = model.result().numerical().create("vr_mnT"+i, "MinVolume");
            mnT.set("data", ds); mnT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mnT.set("expr", "T");
            var avT = model.result().numerical().create("vr_avT"+i, "AvVolume");
            avT.set("data", ds); avT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); avT.set("expr", "T");
            var pin = model.result().numerical().create("vr_pin"+i, "AvSurface");
            pin.set("data", ds); pin.selection().set(new int[]{1}); pin.set("expr", "p");
            var pout = model.result().numerical().create("vr_pout"+i, "AvSurface");
            pout.set("data", ds); pout.selection().set(new int[]{60}); pout.set("expr", "p");
            var tout = model.result().numerical().create("vr_tout"+i, "AvSurface");
            tout.set("data", ds); tout.selection().set(new int[]{60}); tout.set("expr", "T");
            var mvu = model.result().numerical().create("vr_mvu"+i, "MaxVolume");
            mvu.set("data", ds); mvu.selection().set(new int[]{1}); mvu.set("expr", "spf.U");

            double[] vx = mvT.getReal()[0];
            double[] vn = mnT.getReal()[0];
            double[] va = avT.getReal()[0];
            double[] to = tout.getReal()[0];
            double dp = pin.getReal()[0][50] - pout.getReal()[0][50];
            double umax = mvu.getReal()[0][50];
            double vdot = aInlet * v;
            double wpump_mW = dp * vdot * 1000.0;
            double re = v * dCell / nuAir;

            System.out.printf("@@CSV|velocity_rans|%.3f,%.1f,%.4f,%.5f,%.6f,%.5f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.2f%n",
                v, re, umax, dp, vdot, wpump_mW, vx[50], vn[50], va[50], vx[50]-vn[50], vx[60], vx[60]-vn[60], to[50], dt);
            System.out.flush();
        }
        ModelUtil.disconnect();
    }
}
