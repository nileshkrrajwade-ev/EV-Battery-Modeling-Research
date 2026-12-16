import com.comsol.model.*;
import com.comsol.model.util.*;

public class RunMeshLevel4 {
    static final String BASE = "/Users/nileshkumarrajwade/Desktop/COMSOL_Project/3x3_BTMS_Complete_Project";
    static final String MPH = BASE + "/01_COMSOL_Models/3x3_Battery_CHT_Validated.mph";

    public static void main(String[] args) throws Exception {
        ModelUtil.initStandalone(false);
        Model model = ModelUtil.load("Model", MPH);

        double sc = 0.72;
        double baseHmax1 = 0.00645, baseHmin1 = 9.649e-4;
        double baseHmax2 = 0.00342, baseHmin2 = 6.45e-4;
        model.component("comp1").mesh("mesh1").feature("size1").set("custom", "on");
        model.component("comp1").mesh("mesh1").feature("size1").set("hmax", String.format("%.6f", baseHmax1 * sc));
        model.component("comp1").mesh("mesh1").feature("size1").set("hmin", String.format("%.6f", baseHmin1 * sc));
        model.component("comp1").mesh("mesh1").feature("size2").set("custom", "on");
        model.component("comp1").mesh("mesh1").feature("size2").set("hmax", String.format("%.6f", baseHmax2 * sc));
        model.component("comp1").mesh("mesh1").feature("size2").set("hmin", String.format("%.6f", baseHmin2 * sc));
        model.component("comp1").mesh("mesh1").run();
        int nelem = model.component("comp1").mesh("mesh1").getNumElem();
        System.out.println("Extra Fine elements=" + nelem);

        long t0 = System.currentTimeMillis();
        model.study("std1").run();
        double dt = (System.currentTimeMillis() - t0) / 1000.0;

        var mvM = model.result().numerical().create("mvM", "MaxVolume");
        mvM.set("data", "dset1"); mvM.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mvM.set("expr", "T");
        double[] vmx = mvM.getReal()[0];

        var mnM = model.result().numerical().create("mnM", "MinVolume");
        mnM.set("data", "dset1"); mnM.selection().set(new int[]{2,3,4,5,6,7,8,9,10}); mnM.set("expr", "T");
        double[] vmn = mnM.getReal()[0];

        var pinM = model.result().numerical().create("pinM", "AvSurface");
        pinM.set("data", "dset1"); pinM.selection().set(new int[]{1}); pinM.set("expr", "p");
        var poutM = model.result().numerical().create("poutM", "AvSurface");
        poutM.set("data", "dset1"); poutM.selection().set(new int[]{60}); poutM.set("expr", "p");
        double dp = pinM.getReal()[0][50] - poutM.getReal()[0][50];

        int dofs = 0;
        try { dofs = model.sol("sol1").getSize()[0]; } catch (Exception e) {}

        System.out.printf("@@CSV|mesh|Extra Fine,%.2f,%d,%d,%.4f,%.4f,%.4f,%.5f,%.2f%n",
            sc, nelem, dofs, vmx[50], vmn[50], vmx[60], dp, dt);
        ModelUtil.disconnect();
    }
}
