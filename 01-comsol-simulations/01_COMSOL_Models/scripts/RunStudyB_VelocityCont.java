import com.comsol.model.*;
import com.comsol.model.util.*;

public class RunStudyB_VelocityCont {
    static final String BASE = "/Users/nileshkumarrajwade/Desktop/COMSOL_Project/3x3_BTMS_Complete_Project";
    static final String MPH = BASE + "/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph";

    public static void main(String[] args) throws Exception {
        ModelUtil.initStandalone(false);
        Model model = ModelUtil.load("Model", MPH);

        model.param().set("I_app", "6 [A]");

        // Enable pseudo-time stepping in spf for robust convergence at higher Re (0.25 - 0.50 m/s)
        // Also use auxiliary continuation sweep in Stationary step so each v_in starts from previous converged flow!
        var stat = model.study("std1").feature("stat");
        stat.set("useparam", "on");
        stat.set("pname", new String[]{"v_in"});
        stat.set("plistarr", new String[]{"0.05 0.1 0.15 0.2 0.25 0.3 0.35 0.4 0.5"});
        stat.set("punit", new String[]{"m/s"});
        stat.set("pcontinuationmode", "manual");
        stat.set("pcontinuation", new String[]{"v_in"});

        // Configure time step to also use the matching outer parameter from stat
        model.study("std1").feature("time").set("useparam", "on");
        model.study("std1").feature("time").set("pname", new String[]{"v_in"});
        model.study("std1").feature("time").set("plistarr", new String[]{"0.05 0.1 0.15 0.2 0.25 0.3 0.35 0.4 0.5"});
        model.study("std1").feature("time").set("punit", new String[]{"m/s"});

        // Better yet: sequential loop reusing previous solution as initial condition via solver!
        // Let's test sequential loop with pseudo-time stepping AND initmethod=sol!
        stat.set("useparam", "off");
        model.study("std1").feature("time").set("useparam", "off");

        try {
            model.component("comp1").physics("spf").prop("AdvancedSettingProperty").set("UsePseudoTimeStepping", "1");
            System.out.println("Enabled PseudoTimeStepping on spf");
        } catch (Exception e) {
            System.out.println("PseudoTimeStepping prop note: " + e.getMessage());
        }

        var mvT = model.result().numerical().create("vc_mvT", "MaxVolume");
        mvT.set("data", "dset1"); mvT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mvT.set("expr", "T");
        var mnT = model.result().numerical().create("vc_mnT", "MinVolume");
        mnT.set("data", "dset1"); mnT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mnT.set("expr", "T");
        var avT = model.result().numerical().create("vc_avT", "AvVolume");
        avT.set("data", "dset1"); avT.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); avT.set("expr", "T");
        var pin = model.result().numerical().create("vc_pin", "AvSurface");
        pin.set("data", "dset1"); pin.selection().set(new int[]{1}); pin.set("expr", "p");
        var pout = model.result().numerical().create("vc_pout", "AvSurface");
        pout.set("data", "dset1"); pout.selection().set(new int[]{60}); pout.set("expr", "p");
        var tout = model.result().numerical().create("vc_tout", "AvSurface");
        tout.set("data", "dset1"); tout.selection().set(new int[]{60}); tout.set("expr", "T");
        var mvu = model.result().numerical().create("vc_mvu", "MaxVolume");
        mvu.set("data", "dset1"); mvu.selection().set(new int[]{1}); mvu.set("expr", "spf.U");

        double[] vels = {0.05, 0.10, 0.15, 0.20, 0.25, 0.30, 0.40, 0.50};
        double aInlet = 0.064 * 0.065;
        double dCell = 0.018;
        double nuAir = 1.56e-5;

        System.out.println("@@CSV|velocity_header|v_in_m_s,Re_D,Umax_m_s,DeltaP_Pa,Vdot_m3_s,W_pump_mW,Tmax_1500s_K,Tmin_1500s_K,Tavg_1500s_K,DeltaT_1500s_K,Tmax_1800s_K,DeltaT_1800s_K,Tair_out_1500s_K,solve_time_s");
        for (int i = 0; i < vels.length; i++) {
            double v = vels[i];
            model.param().set("v_in", String.format("%.3f [m/s]", v));
            if (i > 0) {
                // Use previous flow solution sol2 as initial guess for Stationary step!
                stat.set("useinitsol", "on");
                stat.set("initmethod", "sol");
                stat.set("initstudy", "std1");
                stat.set("initsoluse", "sol2");
            }
            long t0 = System.currentTimeMillis();
            try {
                model.study("std1").run();
            } catch (Exception ex) {
                System.out.println("WARN v_in=" + v + " failed: " + ex.getMessage());
                break;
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
