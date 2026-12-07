package DCS_UVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataObjects.DataTransfer;
import DataOnly.*;
import Enumerations.FZ;
import Enumerations.LogicConnector;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

import java.util.ArrayList;

public class Roundabout {
    public static void main(String[] args) {
        PetriNet pn = new PetriNet();
        pn.NetworkPort = 1084;
        pn.PetriNetName = "Roundabout";

        //flrs move

        FLRS flrsMove = new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL));

        FLRS flrs_plus = new FLRS(
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM),new FV(FZ.ZR),
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),
                new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),
                new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),	new FV(FZ.PL));

        // Places

        DataFuzzy p_i1 = new DataFuzzy();
        p_i1.SetName("P_i1");
        pn.PlaceList.add(p_i1);

        DataFuzzy p_i2 = new DataFuzzy();
        p_i2.SetName("P_i2");
        pn.PlaceList.add(p_i2);

        DataFuzzy p_i3 = new DataFuzzy();
        p_i3.SetName("P_i3");
        pn.PlaceList.add(p_i3);

        DataFuzzy l1 = new DataFuzzy();
        l1.SetName("L1");
        pn.PlaceList.add(l1);

        DataFuzzy l2 = new DataFuzzy();
        l2.SetName("L2");
        pn.PlaceList.add(l2);

        DataFuzzy l3 = new DataFuzzy();
        l3.SetName("L3");
        pn.PlaceList.add(l3);

        DataFuzzy l12 = new DataFuzzy();
        l12.SetName("L12");
        pn.PlaceList.add(l12);

        DataFuzzy l123 = new DataFuzzy();
        l123.SetName("L123");
        pn.PlaceList.add(l123);

        DataFuzzy e1 = new DataFuzzy();
        e1.SetName("E1");
        pn.PlaceList.add(e1);

        DataFuzzy e2 = new DataFuzzy();
        e2.SetName("E2");
        pn.PlaceList.add(e2);

        DataFuzzy e3 = new DataFuzzy();
        e3.SetName("E3");
        pn.PlaceList.add(e3);

        DataFuzzy p_out1 = new DataFuzzy();
        p_out1.SetName("P_out1");
        pn.PlaceList.add(p_out1);

        DataFuzzy p_out2 = new DataFuzzy();
        p_out2.SetName("P_out2");
        pn.PlaceList.add(p_out2);

        DataTransfer p_out3 = new DataTransfer();
        p_out3.SetName("P_out3");
        p_out3.Value = new TransferOperation("localhost", "1092", "P_R");
        pn.PlaceList.add(p_out3);

        // Constants

        DataFuzzy const033 = new DataFuzzy();
        const033.SetName("Const033");
        const033.SetValue(new Fuzzy(0.33F));
        const033.Printable = false;
        pn.ConstantPlaceList.add(const033);

        // Transitions

        //t1
        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "t1";
        t1.InputPlaceName.add("P_i1");

        GuardMapping grd1 = new GuardMapping();
        grd1.condition = new Condition(t1, "P_i1", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t1 = new ArrayList<>();
        input_t1.add(new PlaceNameWithWeight("P_i1", 1.0F));

        ArrayList<String> output_t1 = new ArrayList<>();
        output_t1.add("L1");

        grd1.Activations.add(new Activation(t1, flrsMove, input_t1, TransitionOperation.FLRS, output_t1));

        t1.GuardMappingList.add(grd1);
        t1.Delay = 0;
        pn.Transitions.add(t1);

        //t2

        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "t2";
        t2.InputPlaceName.add("P_i2");

        GuardMapping grd2 = new GuardMapping();
        grd2.condition = new Condition(t2, "P_i2", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t2 = new ArrayList<>();
        input_t2.add(new PlaceNameWithWeight("P_i2", 1.0F));

        ArrayList<String> output_t2 = new ArrayList<>();
        output_t2.add("L2");

        grd2.Activations.add(new Activation(t2, flrsMove, input_t2, TransitionOperation.FLRS, output_t2));

        t2.GuardMappingList.add(grd2);
        t2.Delay = 0;
        pn.Transitions.add(t2);

        // t3

        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "t3";
        t3.InputPlaceName.add("P_i3");

        GuardMapping grd3 = new GuardMapping();
        grd3.condition = new Condition(t3, "P_i3", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t3 = new ArrayList<>();
        input_t3.add(new PlaceNameWithWeight("P_i3", 1.0F));

        ArrayList<String> output_t3 = new ArrayList<>();
        output_t3.add("L3");

        grd3.Activations.add(new Activation(t3, flrsMove, input_t3, TransitionOperation.FLRS, output_t3));

        t3.GuardMappingList.add(grd3);
        t3.Delay = 0;
        pn.Transitions.add(t3);


        //t12

        PetriTransition t12 = new PetriTransition(pn);
        t12.TransitionName = "t12";
        t12.InputPlaceName.add("L1");
        t12.InputPlaceName.add("L2");

        GuardMapping grd12 = new GuardMapping();

        Condition c1 = new Condition(t12, "L1", TransitionCondition.NotNull);
        Condition c2 = new Condition(t12, "L2", TransitionCondition.NotNull);
        c1.SetNextCondition(LogicConnector.AND,c2);
        grd12.condition = c1;

        ArrayList<PlaceNameWithWeight> input_t12 = new ArrayList<>();
        input_t12.add(new PlaceNameWithWeight("L1", 1.0F));
        input_t12.add(new PlaceNameWithWeight("L2", 1.0F));

        ArrayList<String> output_t12 = new ArrayList<>();
        output_t12.add("L12");

        grd12.Activations.add(new Activation(t12, flrs_plus, input_t12, TransitionOperation.FLRS, output_t12));

        t12.GuardMappingList.add(grd12);
        t12.Delay = 0;
        pn.Transitions.add(t12);

        // t4

        PetriTransition t4 = new PetriTransition(pn);
        t4.TransitionName = "t4";
        t4.InputPlaceName.add("L12");
        t4.InputPlaceName.add("L3");

        GuardMapping grd4 = new GuardMapping();

        Condition c3 = new Condition(t4, "L12", TransitionCondition.NotNull);
        Condition c4 = new Condition(t4, "L3", TransitionCondition.NotNull);
        c3.SetNextCondition(LogicConnector.AND,c4);
        grd4.condition = c3;

        ArrayList<PlaceNameWithWeight> input_t4 = new ArrayList<>();
        input_t4.add(new PlaceNameWithWeight("L12", 1.0F));
        input_t4.add(new PlaceNameWithWeight("L3", 1.0F));

        ArrayList<String> output_t4 = new ArrayList<>();
        output_t4.add("L123");

        grd4.Activations.add(new Activation(t4, flrs_plus, input_t4, TransitionOperation.FLRS, output_t4));

        t4.GuardMappingList.add(grd4);
        t4.Delay = 0;
        pn.Transitions.add(t4);

        // ts

        PetriTransition ts = new PetriTransition(pn);
        ts.TransitionName = "ts";
        ts.InputPlaceName.add("L123");

        ArrayList<PlaceNameWithWeight> input_ts1 = new ArrayList<>();
        input_ts1.add(new PlaceNameWithWeight("L123",1.0F));
        input_ts1.add(new PlaceNameWithWeight("Const033",0.33F));

        ArrayList<PlaceNameWithWeight> input_ts2 = new ArrayList<>();
        input_ts2.add(new PlaceNameWithWeight("L123",1.0F));
        input_ts2.add(new PlaceNameWithWeight("Const033",0.33F));

        ArrayList<PlaceNameWithWeight> input_ts3 = new ArrayList<>();
        input_ts3.add(new PlaceNameWithWeight("L123",1.0F));
        input_ts3.add(new PlaceNameWithWeight("Const033",0.33F));

        GuardMapping grdts = new GuardMapping();

        grdts.condition = new Condition(ts,"L123",TransitionCondition.NotNull);

        grdts.Activations.add(new Activation(input_ts1,TransitionOperation.Prod_Fuzzy,"E1",ts));
        grdts.Activations.add(new Activation(input_ts2,TransitionOperation.Prod_Fuzzy,"E2",ts));
        grdts.Activations.add(new Activation(input_ts3,TransitionOperation.Prod_Fuzzy,"E3",ts));

        ts.GuardMappingList.add(grdts);
        ts.Delay=0;
        pn.Transitions.add(ts);

        // t5

        PetriTransition t5 = new PetriTransition(pn);
        t5.TransitionName = "t5";
        t5.InputPlaceName.add("E1");

        GuardMapping grd5 = new GuardMapping();
        grd5.condition = new Condition(t5, "E1", TransitionCondition.NotNull);

        grd5.Activations.add(new Activation(t5,"E1",TransitionOperation.Move,"P_out1"));

        t5.GuardMappingList.add(grd5);
        t5.Delay = 0;
        pn.Transitions.add(t5);

        // t6

        PetriTransition t6 = new PetriTransition(pn);
        t6.TransitionName = "t6";
        t6.InputPlaceName.add("E2");
        GuardMapping grd6 = new GuardMapping();
        grd6.condition = new Condition(t6, "E2", TransitionCondition.NotNull);

        grd6.Activations.add(new Activation(t6,"E2",TransitionOperation.Move, "P_out2"));

        t6.GuardMappingList.add(grd6);
        t6.Delay = 0;
        pn.Transitions.add(t6);

        // t7

        PetriTransition t7 = new PetriTransition(pn);
        t7.TransitionName = "t7";
        t7.InputPlaceName.add("E3");

        GuardMapping grd7 = new GuardMapping();
        grd7.condition = new Condition(t7, "E3", TransitionCondition.NotNull);

        grd7.Activations.add(new Activation(t7,"E3",TransitionOperation.SendOverNetwork,"P_out3"));

        t7.GuardMappingList.add(grd7);
        t7.Delay = 0;
        pn.Transitions.add(t7);

        // frame

        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}
