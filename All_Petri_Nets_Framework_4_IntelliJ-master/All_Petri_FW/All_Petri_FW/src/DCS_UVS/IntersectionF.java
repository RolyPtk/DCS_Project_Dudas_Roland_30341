package DCS_UVS;

import java.util.ArrayList;
import Components.Activation;
import Components.Condition;
import Components.GuardMapping;
import Components.PetriNet;
import Components.PetriNetWindow;
import Components.PetriTransition;
import DataObjects.DataFuzzy;
import DataObjects.DataTransfer;
import DataOnly.FLRS;
import DataOnly.FV;
import DataOnly.Fuzzy;
import DataOnly.PlaceNameWithWeight;
import DataOnly.TransferOperation;
import Enumerations.FZ;
import Enumerations.LogicConnector;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

public class IntersectionF {

    // 1x1 FLRS Move (equivalent to adding 0 / ZR in FLRS+)
    static FLRS flrsMove() {
        return new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL));
    }

    // 2x2 FLRS+ Adder table
    static FLRS flrsPlus() {
        return new FLRS(
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR),
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),
                new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),
                new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL), new FV(FZ.PL)
        );
    }

    static DataFuzzy addFuzzyPlace(PetriNet pn, String name) {
        DataFuzzy p = new DataFuzzy();
        p.SetName(name);
        pn.PlaceList.add(p);
        return p;
    }

    static void addConstant(PetriNet pn, String name, float value) {
        DataFuzzy c = new DataFuzzy();
        c.SetName(name);
        c.SetValue(new Fuzzy(value));
        c.Printable = false;
        pn.ConstantPlaceList.add(c);
    }

    static void addAdder(PetriNet pn, String name, String in1, String in2, String out) {
        PetriTransition t = new PetriTransition(pn);
        t.TransitionName = name;
        t.InputPlaceName.add(in1);
        t.InputPlaceName.add(in2);

        ArrayList<String> output = new ArrayList<>();
        output.add(out);

        // Guard 1: Both in1 and in2 have tokens -> add them with 2x2 FLRS+
        Condition cBoth1 = new Condition(t, in1, TransitionCondition.NotNull);
        Condition cBoth2 = new Condition(t, in2, TransitionCondition.NotNull);
        cBoth1.SetNextCondition(LogicConnector.AND, cBoth2);

        GuardMapping grdBoth = new GuardMapping();
        grdBoth.condition = cBoth1;
        ArrayList<PlaceNameWithWeight> inputBoth = new ArrayList<>();
        inputBoth.add(new PlaceNameWithWeight(in1, 1F));
        inputBoth.add(new PlaceNameWithWeight(in2, 1F));
        grdBoth.Activations.add(new Activation(t, flrsPlus(), inputBoth, TransitionOperation.FLRS, output));
        t.GuardMappingList.add(grdBoth);

        // Guard 2: Only in1 has a token (in2 is Null) -> forward in1 via FLRS Move
        Condition cOnly1_a = new Condition(t, in1, TransitionCondition.NotNull);
        Condition cOnly1_b = new Condition(t, in2, TransitionCondition.IsNull);
        cOnly1_a.SetNextCondition(LogicConnector.AND, cOnly1_b);

        GuardMapping grdOnly1 = new GuardMapping();
        grdOnly1.condition = cOnly1_a;
        ArrayList<PlaceNameWithWeight> inputOnly1 = new ArrayList<>();
        inputOnly1.add(new PlaceNameWithWeight(in1, 1F));
        grdOnly1.Activations.add(new Activation(t, flrsMove(), inputOnly1, TransitionOperation.FLRS, output));
        t.GuardMappingList.add(grdOnly1);

        // Guard 3: Only in2 has a token (in1 is Null) -> forward in2 via FLRS Move
        Condition cOnly2_a = new Condition(t, in1, TransitionCondition.IsNull);
        Condition cOnly2_b = new Condition(t, in2, TransitionCondition.NotNull);
        cOnly2_a.SetNextCondition(LogicConnector.AND, cOnly2_b);

        GuardMapping grdOnly2 = new GuardMapping();
        grdOnly2.condition = cOnly2_a;
        ArrayList<PlaceNameWithWeight> inputOnly2 = new ArrayList<>();
        inputOnly2.add(new PlaceNameWithWeight(in2, 1F));
        grdOnly2.Activations.add(new Activation(t, flrsMove(), inputOnly2, TransitionOperation.FLRS, output));
        t.GuardMappingList.add(grdOnly2);

        t.Delay = 0;
        pn.Transitions.add(t);
    }

    static Activation split(PetriTransition t, String constant, String out) {
        ArrayList<PlaceNameWithWeight> in = new ArrayList<>();
        in.add(new PlaceNameWithWeight("P_i", 1F));
        in.add(new PlaceNameWithWeight(constant, 1F));
        return new Activation(in, TransitionOperation.Prod_Fuzzy, out, t);
    }

    public static void main(String[] args) {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Intersection";
        pn.NetworkPort = 1080;

        for (int k = 1; k <= 4; k++) {
            addFuzzyPlace(pn, "P_i" + k);
        }

        addFuzzyPlace(pn, "P_s1");
        addFuzzyPlace(pn, "P_s2");
        addFuzzyPlace(pn, "P_i");

        for (int k = 1; k <= 4; k++) {
            addFuzzyPlace(pn, "P_o" + k);
            DataTransfer pOut = new DataTransfer();
            pOut.SetName("P_out" + k);
            pOut.Value = new TransferOperation("localhost", "1100", "P_o" + k);
            pn.PlaceList.add(pOut);
        }

        // Split constants in ConstantPlaceList
        addConstant(pn, "p25", 0.25F);
        addConstant(pn, "p05", 0.50F);
        addConstant(pn, "p012", 0.12F);

        addAdder(pn, "t1", "P_i1", "P_i2", "P_s1");
        addAdder(pn, "t2", "P_i3", "P_i4", "P_s2");
        addAdder(pn, "t3", "P_s1", "P_s2", "P_i");

        // t_s: split P_i into P_o1..P_o4 using Prod_Fuzzy
        PetriTransition ts = new PetriTransition(pn);
        ts.TransitionName = "t_s";
        ts.InputPlaceName.add("P_i");

        GuardMapping grdS = new GuardMapping();
        grdS.condition = new Condition(ts, "P_i", TransitionCondition.NotNull);
        grdS.Activations.add(split(ts, "p25", "P_o1"));
        grdS.Activations.add(split(ts, "p05", "P_o2"));
        grdS.Activations.add(split(ts, "p012", "P_o3"));
        grdS.Activations.add(split(ts, "p012", "P_o4"));
        ts.GuardMappingList.add(grdS);
        ts.Delay = 0;
        pn.Transitions.add(ts);

        // t_out1..4: send P_o1..P_o4 over network to ExitLanesF (port 1100)
        for (int k = 1; k <= 4; k++) {
            PetriTransition t = new PetriTransition(pn);
            t.TransitionName = "t_out" + k;
            t.InputPlaceName.add("P_o" + k);

            GuardMapping grd = new GuardMapping();
            grd.condition = new Condition(t, "P_o" + k, TransitionCondition.NotNull);
            grd.Activations.add(new Activation(t, "P_o" + k, TransitionOperation.SendOverNetwork, "P_out" + k));
            t.GuardMappingList.add(grd);
            t.Delay = 0;
            pn.Transitions.add(t);
        }

        System.out.println("Intersection started \n ------------------------------");
        pn.Delay = 1000;

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}