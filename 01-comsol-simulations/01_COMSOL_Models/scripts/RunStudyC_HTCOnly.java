import com.comsol.model.*;
import com.comsol.model.util.*;

public class RunStudyC_HTCOnly {
    static final String BASE = "/Users/nileshkumarrajwade/Desktop/COMSOL_Project/3x3_BTMS_Complete_Project";
    static final String MPH = BASE + "/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph";

    public static void main(String[] args) throws Exception {
        ModelUtil.initStandalone(false);
        Model modelH = ModelUtil.load("ModelH", MPH);
        modelH.component("comp1").physics("spf").active(false);
        modelH.component("comp1").multiphysics("nitf1").active(false);
        modelH.component("comp1").physics("ht").selection().set(new int[]{2,3,4,5,6,7,8,9,10});
        modelH.component("comp1").physics("ht").feature("ifl1").active(false);
        modelH.component("comp1").physics("ht").feature("ofl1").active(false);
        modelH.study("std1").feature("stat").active(false);
        modelH.study("std1").feature("time").set("activate", new String[]{"spf", "off", "ht", "on", "frame:spatial1", "on", "frame:material1", "on"});
        modelH.study("std1").feature("time").set("usesol", "off");
        modelH.study("std1").feature("time").set("useinitsol", "off");

        // Remove old solver sequences so std1.run() creates clean sol1 / dset1
        for (String st : modelH.sol().tags()) {
            modelH.sol().remove(st);
        }

        // Select all lateral cylinder boundaries (0 < x < 58 mm, 0 < y < 58 mm, 1 mm < z < 64 mm)
        var box = modelH.component("comp1").selection().create("box_lat", "Box");
        box.set("entitydim", 2);
        box.set("condition", "intersects");
        box.set("xmin", -0.0005); box.set("xmax", 0.0585);
        box.set("ymin", -0.0005); box.set("ymax", 0.0585);
        box.set("zmin", 0.005);   box.set("zmax", 0.060);
        int[] latBnds = box.entities();
        System.out.println("Lateral cell boundaries count: " + latBnds.length);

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
                // Find active dataset tag (first Solution dataset)
                String dset = modelH.result().dataset().tags()[0];
                var mv = modelH.result().numerical().create("mvH", "MaxVolume");
                mv.set("data", dset); mv.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mv.set("expr", "T");
                double[] vx = mv.getReal()[0];
                var mn = modelH.result().numerical().create("mnH", "MinVolume");
                mn.set("data", dset); mn.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mn.set("expr", "T");
                double[] vn = mn.getReal()[0];
                var av = modelH.result().numerical().create("avH", "AvVolume");
                av.set("data", dset); av.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); av.set("expr", "T");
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
