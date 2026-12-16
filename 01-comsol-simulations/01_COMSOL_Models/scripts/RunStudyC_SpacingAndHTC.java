import com.comsol.model.*;
import com.comsol.model.util.*;
import java.io.*;

public class RunStudyC_SpacingAndHTC {
    static final String BASE = "/Users/nileshkumarrajwade/Desktop/COMSOL_Project/3x3_BTMS_Complete_Project";
    static final String MPH = BASE + "/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph";

    public static void main(String[] args) throws Exception {
        ModelUtil.initStandalone(false);

        // === STUDY C1: INTER-CELL SPACING SWEEP (S_gap = 1, 2, 3, 5, 7 mm) ===
        double[] gaps = {1.0, 2.0, 3.0, 5.0, 7.0};
        System.out.println("@@CSV|spacing_header|S_gap_mm,pitch_mm,duct_W_mm,duct_L_mm,num_elements,Tmax_1500s_K,Tmin_1500s_K,Tavg_1500s_K,DeltaT_1500s_K,Tmax_1800s_K,DeltaT_1800s_K,DeltaP_Pa,W_pump_mW,pack_footprint_cm2");
        for (int i = 0; i < gaps.length; i++) {
            double sg = gaps[i];
            Model model = ModelUtil.load("Model_" + i, MPH);
            model.param().set("S_gap", String.format("%.1f [mm]", sg));
            model.param().set("I_app", "6 [A]");
            model.param().set("v_in", "0.1 [m/s]");

            model.component("comp1").geom("geom1").run();
            model.component("comp1").mesh("mesh1").run();
            int nelem = model.component("comp1").mesh("mesh1").getNumElem();

            double pitch = 18.0 + sg;
            double wDuct = 3.0 * pitch + 4.0; // mm
            double lDuct = 3.0 * pitch + 40.0; // mm
            double xMaxM = (lDuct - 15.0) / 1000.0;
            int inBnd = 1, outBnd = 60;

            model.study("std1").run();

            var bx1 = model.result().numerical().create("bx1", "AvSurface");
            bx1.set("data", "dset1"); bx1.selection().set(new int[]{1}); bx1.set("expr", "x");
            var bx60 = model.result().numerical().create("bx60", "AvSurface");
            bx60.set("data", "dset1"); bx60.selection().set(new int[]{60}); bx60.set("expr", "x");
            double x1 = bx1.getReal()[0][0], x60 = bx60.getReal()[0][0];
            System.out.printf("  S_gap=%.1fmm: bnd1 x=%.4f, bnd60 x=%.4f (expected %.4f)%n", sg, x1, x60, xMaxM);

            var mv = model.result().numerical().create("mv", "MaxVolume");
            mv.set("data", "dset1"); mv.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mv.set("expr", "T");
            double[] vx = mv.getReal()[0];

            var mn = model.result().numerical().create("mn", "MinVolume");
            mn.set("data", "dset1"); mn.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mn.set("expr", "T");
            double[] vn = mn.getReal()[0];

            var av = model.result().numerical().create("av", "AvVolume");
            av.set("data", "dset1"); av.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); av.set("expr", "T");
            double[] va = av.getReal()[0];

            var pin = model.result().numerical().create("pin", "AvSurface");
            pin.set("data", "dset1"); pin.selection().set(new int[]{inBnd}); pin.set("expr", "p");
            var pout = model.result().numerical().create("pout", "AvSurface");
            pout.set("data", "dset1"); pout.selection().set(new int[]{outBnd}); pout.set("expr", "p");
            double dp = pin.getReal()[0][50] - pout.getReal()[0][50];

            double aInlet = (wDuct / 1000.0) * 0.065;
            double wpump_mW = dp * aInlet * 0.1 * 1000.0;
            double footprint_cm2 = (3 * pitch) * (3 * pitch) / 100.0;

            System.out.printf("@@CSV|spacing|%.1f,%.1f,%.1f,%.1f,%d,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.5f,%.5f,%.2f%n",
                sg, pitch, wDuct, lDuct, nelem, vx[50], vn[50], va[50], vx[50]-vn[50], vx[60], vx[60]-vn[60], dp, wpump_mW, footprint_cm2);
            System.out.flush();
            ModelUtil.remove("Model_" + i);
        }

        // === STUDY C2: EFFECTIVE HTC (h) SENSITIVITY SWEEP (Solid-Only Convective Model) ===
        // Evaluate h = 5 to 200 W/(m^2*K) on Domains 2..10 cylindrical surfaces at 2C (and 3C, 4C)
        Model modelH = ModelUtil.load("ModelH", MPH);
        modelH.component("comp1").physics("spf").active(false);
        modelH.component("comp1").multiphysics("nitf1").active(false);
        modelH.component("comp1").physics("ht").selection().set(new int[]{2,3,4,5,6,7,8,9,10});
        modelH.component("comp1").physics("ht").feature("fluid1").active(false);
        modelH.component("comp1").physics("ht").feature("ifl1").active(false);
        modelH.component("comp1").physics("ht").feature("ofl1").active(false);
        modelH.study("std1").feature("stat").active(false);
        modelH.study("std1").feature("time").set("activate", new String[]{"spf", "off", "ht", "on", "frame:spatial1", "on", "frame:material1", "on"});
        modelH.study("std1").feature("time").set("usesol", "off");
        modelH.study("std1").feature("time").set("useinitsol", "off");

        // Add Heat Flux convective BC on all cell lateral boundaries
        // From dmodel/check: boundaries of cells 2..10 that are NOT top/bottom ins1:
        // Wait: in solid-only mode, outer boundaries of domains 2..10 minus top/bottom (ins1)!
        // Let's find all lateral boundaries of domains 2..10 programmatically using AvSurface z!
        int[] insBnds = modelH.component("comp1").physics("ht").feature("ins1").selection().entities();
        java.util.Set<Integer> insSet = new java.util.HashSet<>();
        for (int b : insBnds) insSet.add(b);
        // Also exclude duct outer walls (1,2,3,4,5,60)
        // Let's check which boundaries belong to Domains 2..10 lateral walls via heat flux BC on all exterior boundaries of selection [2..10]
        // Actually in COMSOL, if ht selection is [2..10], exterior boundaries of [2..10] are all cell faces (lateral + top + bottom).
        // ins1 already has top/bottom cell faces! So any boundary in [6..59] not in insSet is a lateral cylinder face!
        java.util.List<Integer> latList = new java.util.ArrayList<>();
        for (int b = 6; b <= 59; b++) {
            if (!insSet.contains(b)) latList.add(b);
        }
        int[] latBnds = latList.stream().mapToInt(Integer::intValue).toArray();
        System.out.println("Lateral cell boundaries count: " + latBnds.length + " -> " + java.util.Arrays.toString(latBnds));

        modelH.param().set("h_conv", "20 [W/(m^2*K)]");
        var hf = modelH.component("comp1").physics("ht").create("hf1", "HeatFluxBoundary", 2);
        hf.selection().set(latBnds);
        hf.set("HeatFluxType", "ConvectiveHeatFlux");
        hf.set("h", "h_conv");
        hf.set("Text", "T_amb");

        double[] hVals = {5, 10, 20, 35, 50, 75, 100, 150, 200};
        double[] cRatesH = {2.0, 3.0, 4.0};
        System.out.println("@@CSV|htc_header|c_rate,I_app_A,h_W_m2K,Tmax_1500s_K,Tmin_1500s_K,Tavg_1500s_K,Tmax_1800s_K,DeltaT_rad_1500s_K");
        for (double cr : cRatesH) {
            double I = cr * 3.0;
            modelH.param().set("I_app", String.format("%.1f [A]", I));
            for (double h : hVals) {
                modelH.param().set("h_conv", String.format("%.1f [W/(m^2*K)]", h));
                modelH.study("std1").run();
                var mv = modelH.result().numerical().create("mvH", "MaxVolume");
                mv.set("data", "dset1"); mv.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mv.set("expr", "T");
                double[] vx = mv.getReal()[0];
                var mn = modelH.result().numerical().create("mnH", "MinVolume");
                mn.set("data", "dset1"); mn.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mn.set("expr", "T");
                double[] vn = mn.getReal()[0];
                var av = modelH.result().numerical().create("avH", "AvVolume");
                av.set("data", "dset1"); av.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); av.set("expr", "T");
                double[] va = av.getReal()[0];
                modelH.result().numerical().remove("mvH");
                modelH.result().numerical().remove("mnH");
                modelH.result().numerical().remove("avH");
                System.out.printf("@@CSV|htc|%.1f,%.1f,%.1f,%.4f,%.4f,%.4f,%.4f,%.4f%n",
                    cr, I, h, vx[50], vn[50], va[50], vx[60], vx[50]-vn[50]);
                System.out.flush();
            }
        }
        ModelUtil.disconnect();
    }
}
