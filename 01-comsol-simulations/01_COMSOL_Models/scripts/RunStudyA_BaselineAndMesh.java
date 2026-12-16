import com.comsol.model.*;
import com.comsol.model.util.*;
import java.io.*;

public class RunStudyA_BaselineAndMesh {
    static final String BASE = "/Users/nileshkumarrajwade/Desktop/COMSOL_Project/3x3_BTMS_Complete_Project";
    static final String MPH = BASE + "/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph";

    static void exportPlot(Model model, String pgTag, String outPath, int w, int h) {
        String tag = "exp_" + pgTag;
        try { model.result().export().remove(tag); } catch (Exception e) {}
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

        // 1. Export transient_baseline_2C.csv (0..1800s)
        var mvAll = model.result().numerical().create("mv_all", "MaxVolume");
        mvAll.set("data", "dset1"); mvAll.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mvAll.set("expr", "T");
        double[] tmax = mvAll.getReal()[0];

        var mnAll = model.result().numerical().create("mn_all", "MinVolume");
        mnAll.set("data", "dset1"); mnAll.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mnAll.set("expr", "T");
        double[] tmin = mnAll.getReal()[0];

        var avAll = model.result().numerical().create("av_all", "AvVolume");
        avAll.set("data", "dset1"); avAll.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); avAll.set("expr", "T");
        double[] tavg = avAll.getReal()[0];

        var mvR1 = model.result().numerical().create("mv_r1", "MaxVolume");
        mvR1.set("data", "dset1"); mvR1.selection().set(new int[]{2,3,4}); mvR1.set("expr", "T");
        double[] tr1 = mvR1.getReal()[0];

        var mvR2 = model.result().numerical().create("mv_r2", "MaxVolume");
        mvR2.set("data", "dset1"); mvR2.selection().set(new int[]{5,6,7}); mvR2.set("expr", "T");
        double[] tr2 = mvR2.getReal()[0];

        var mvR3 = model.result().numerical().create("mv_r3", "MaxVolume");
        mvR3.set("data", "dset1"); mvR3.selection().set(new int[]{8,9,10}); mvR3.set("expr", "T");
        double[] tr3 = mvR3.getReal()[0];

        var avOut = model.result().numerical().create("av_tout", "AvSurface");
        avOut.set("data", "dset1"); avOut.selection().set(new int[]{60}); avOut.set("expr", "T");
        double[] tout = avOut.getReal()[0];

        System.out.println("@@CSV|transient_header|time_s,Tmax_K,Tmin_K,Tavg_K,DeltaT_K,TRow1_max_K,TRow2_max_K,TRow3_max_K,Tair_out_K");
        for (int i = 0; i < tmax.length; i++) {
            double t = i * 30.0;
            System.out.printf("@@CSV|transient|%.0f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f,%.4f%n",
                t, tmax[i], tmin[i], tavg[i], tmax[i]-tmin[i], tr1[i], tr2[i], tr3[i], tout[i]);
        }

        // 2. Export per-cell matrix at 1500s (idx 50) & 1800s (idx 60)
        System.out.println("@@CSV|cell_matrix_header|domain,row,col,x_mm,y_mm,Tmin_1500s_K,Tavg_1500s_K,Tmax_1500s_K,Tmax_1800s_K");
        for (int d = 2; d <= 10; d++) {
            int idx = d - 2;
            int row = (idx / 3) + 1;
            int col = (idx % 3) + 1;
            double x = 9.0 + (row - 1) * 20.0;
            double y = 9.0 + (col - 1) * 20.0;
            var mv = model.result().numerical().create("mvc"+d, "MaxVolume");
            mv.set("data", "dset1"); mv.selection().set(new int[]{d}); mv.set("expr", "T");
            double[] vx = mv.getReal()[0];
            var mn = model.result().numerical().create("mnc"+d, "MinVolume");
            mn.set("data", "dset1"); mn.selection().set(new int[]{d}); mn.set("expr", "T");
            double[] vn = mn.getReal()[0];
            var av = model.result().numerical().create("avc"+d, "AvVolume");
            av.set("data", "dset1"); av.selection().set(new int[]{d}); av.set("expr", "T");
            double[] va = av.getReal()[0];
            System.out.printf("@@CSV|cell_matrix|%d,%d,%d,%.1f,%.1f,%.4f,%.4f,%.4f,%.4f%n",
                d, row, col, x, y, vn[50], va[50], vx[50], vx[60]);
        }

        // 3. Configure and export COMSOL 3D/2D renders
        // Fig01: Geometry view (Mesh/Geometry plot with wireframe duct + solid cells)
        var pgGeom = model.result().create("pg_geom", "PlotGroup3D");
        pgGeom.set("data", "dset1");
        pgGeom.set("showlegends", "off");
        pgGeom.set("edges", "on");
        var volGeom = pgGeom.create("vol_geom", "Volume");
        volGeom.create("sel1", "Selection").selection().set(new int[]{2,3,4,5,6,7,8,9,10});
        volGeom.set("expr", "1");
        volGeom.set("coloring", "uniform");
        volGeom.set("color", "custom");
        volGeom.set("customcolor", new double[]{0.20, 0.44, 0.72});
        exportPlot(model, "pg_geom", BASE + "/03_Figures_and_Plots/Fig01_COMSOL_Geometry.png", 1600, 1100);

        // Fig04: pg5 (2C Temperature & Streamlines at 1500s) - clean range
        model.result("pg5").set("t", "1500");
        model.result("pg5").set("solnum", "51");
        model.result("pg5").feature("vol1").set("rangecoloractive", "off");
        exportPlot(model, "pg5", BASE + "/03_Figures_and_Plots/Fig04_COMSOL_2C_Temp_Streamlines_1500s.png", 1600, 1100);

        // Fig10: 2D Mid-Plane Velocity Slice (z = 32.5 mm)
        var pgVel = model.result().create("pg_vel2d", "PlotGroup3D");
        pgVel.set("data", "dset1");
        pgVel.set("solnum", "51");
        var slcZ = pgVel.create("slcZ", "Slice");
        slcZ.set("expr", "spf.U");
        slcZ.set("unit", "m/s");
        slcZ.set("quickplane", "xy");
        slcZ.set("quickzmethod", "coord");
        slcZ.set("quickz", "0.0325");
        slcZ.set("colortable", "RainbowLight");
        exportPlot(model, "pg_vel2d", BASE + "/03_Figures_and_Plots/Fig10_COMSOL_Velocity_Slice_z32_5mm.png", 1600, 1100);

        // Fig11: Combined 3D Multislice Velocity + Cell Temperature + Arrows
        var pgComb = model.result().create("pg_comb", "PlotGroup3D");
        pgComb.set("data", "dset1");
        pgComb.set("solnum", "51");
        var volT = pgComb.create("volT", "Volume");
        volT.create("sel1", "Selection").selection().set(new int[]{2,3,4,5,6,7,8,9,10});
        volT.set("expr", "T");
        volT.set("colortable", "Rainbow");
        var slcV = pgComb.create("slcV", "Slice");
        slcV.set("expr", "spf.U");
        slcV.set("quickplane", "xy");
        slcV.set("quickzmethod", "coord");
        slcV.set("quickz", "0.0325");
        slcV.set("colortable", "ThermalLight");
        var arw = pgComb.create("arw", "ArrowVolume");
        arw.set("expr", new String[]{"u", "v", "w"});
        arw.set("arrowlength", "proportional");
        arw.set("xnumber", 10);
        arw.set("ynumber", 8);
        arw.set("znumber", 3);
        arw.set("color", "black");
        exportPlot(model, "pg_comb", BASE + "/03_Figures_and_Plots/Fig11_COMSOL_Combined_Velocity_Temp_3D.png", 1600, 1100);

        // Save updated plot groups in validated model
        model.save(MPH);

        // 4. Mesh Independence Study (4 levels via scale factor on size1 & size2)
        String[] labels = {"Coarse", "Normal (Baseline)", "Fine", "Extra Fine"};
        double[] scales = {1.35, 1.00, 0.80, 0.68};
        double baseHmax1 = 0.00645, baseHmin1 = 9.649e-4;
        double baseHmax2 = 0.00342, baseHmin2 = 6.45e-4;

        System.out.println("@@CSV|mesh_header|level,scale,num_elements,dofs_flow,Tmax_1500s_K,Tmin_1500s_K,Tmax_1800s_K,DeltaP_Pa,solve_time_s");
        for (int k = 0; k < labels.length; k++) {
            double sc = scales[k];
            model.component("comp1").mesh("mesh1").feature("size1").set("custom", "on");
            model.component("comp1").mesh("mesh1").feature("size1").set("hmax", String.format("%.6f", baseHmax1 * sc));
            model.component("comp1").mesh("mesh1").feature("size1").set("hmin", String.format("%.6f", baseHmin1 * sc));
            model.component("comp1").mesh("mesh1").feature("size2").set("custom", "on");
            model.component("comp1").mesh("mesh1").feature("size2").set("hmax", String.format("%.6f", baseHmax2 * sc));
            model.component("comp1").mesh("mesh1").feature("size2").set("hmin", String.format("%.6f", baseHmin2 * sc));
            model.component("comp1").mesh("mesh1").run();
            int nelem = model.component("comp1").mesh("mesh1").getNumElem();
            System.out.println("=== Mesh " + labels[k] + " elements=" + nelem + " ===");

            long t0 = System.currentTimeMillis();
            model.study("std1").run();
            double dt = (System.currentTimeMillis() - t0) / 1000.0;

            var mvM = model.result().numerical().create("mvM"+k, "MaxVolume");
            mvM.set("data", "dset1"); mvM.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mvM.set("expr", "T");
            double[] vmx = mvM.getReal()[0];

            var mnM = model.result().numerical().create("mnM"+k, "MinVolume");
            mnM.set("data", "dset1"); mnM.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mnM.set("expr", "T");
            double[] vmn = mnM.getReal()[0];

            var pinM = model.result().numerical().create("pinM"+k, "AvSurface");
            pinM.set("data", "dset1"); pinM.selection().set(new int[]{1}); pinM.set("expr", "p");
            var poutM = model.result().numerical().create("poutM"+k, "AvSurface");
            poutM.set("data", "dset1"); poutM.selection().set(new int[]{60}); poutM.set("expr", "p");
            double dp = pinM.getReal()[0][50] - poutM.getReal()[0][50];

            int dofs = 0;
            try { dofs = model.sol("sol1").getSize()[0]; } catch (Exception e) {}

            System.out.printf("@@CSV|mesh|%s,%.2f,%d,%d,%.4f,%.4f,%.4f,%.5f,%.2f%n",
                labels[k], sc, nelem, dofs, vmx[50], vmn[50], vmx[60], dp, dt);
            System.out.flush();
        }
        ModelUtil.disconnect();
    }
}
