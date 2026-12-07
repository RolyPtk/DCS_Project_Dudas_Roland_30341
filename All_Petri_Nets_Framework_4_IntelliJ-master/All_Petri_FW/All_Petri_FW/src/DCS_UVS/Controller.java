package DCS_UVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataObjects.DataInteger;
import DataObjects.DataTransfer;
import DataOnly.*;
import Enumerations.FZ;
import Enumerations.LogicConnector;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;
import java.util.ArrayList;

public class Controller {

    static FLRS flrsMove() {
        return new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL));
    }

    public static void main(String[] args) {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Controller";
        pn.NetworkPort = 1086;

        //PLACES

        //fuzzy places

        DataFuzzy r1r2r3r4 = new DataFuzzy();
        r1r2r3r4.SetName("r1r2r3r4");
        r1r2r3r4.SetValue(new Fuzzy(0.0F));
        pn.PlaceList.add(r1r2r3r4);

        DataFuzzy g1r2r3r4 = new DataFuzzy();
        g1r2r3r4.SetName("g1r2r3r4");
        pn.PlaceList.add(g1r2r3r4);

        DataFuzzy y1r2r3r4 = new DataFuzzy();
        y1r2r3r4.SetName("y1r2r3r4");
        pn.PlaceList.add(y1r2r3r4);

        DataFuzzy r1g2r3r4 = new DataFuzzy();
        r1g2r3r4.SetName("r1g2r3r4");
        pn.PlaceList.add(r1g2r3r4);

        DataFuzzy r1y2r3r4 = new DataFuzzy();
        r1y2r3r4.SetName("r1y2r3r4");
        pn.PlaceList.add(r1y2r3r4);

        DataFuzzy r1r2g3r4 = new DataFuzzy();
        r1r2g3r4.SetName("r1r2g3r4");
        pn.PlaceList.add(r1r2g3r4);

        DataFuzzy r1r2y3r4 = new DataFuzzy();
        r1r2y3r4.SetName("r1r2y3r4");
        pn.PlaceList.add(r1r2y3r4);

        DataFuzzy r1r2r3g4 = new DataFuzzy();
        r1r2r3g4.SetName("r1r2r3g4");
        pn.PlaceList.add(r1r2r3g4);

        DataFuzzy r1r2r3y4 = new DataFuzzy();
        r1r2r3y4.SetName("r1r2r3y4");
        pn.PlaceList.add(r1r2r3y4);

        DataFuzzy ini = new DataFuzzy();
        ini.SetName("ini");
        ini.SetValue(new Fuzzy(0.0F));
        pn.PlaceList.add(ini);

        // integer places
        DataInteger d1 = new DataInteger();
        d1.SetName("d1");
        d1.SetValue(5);
        pn.PlaceList.add(d1);

        DataInteger d2 = new DataInteger();
        d2.SetName("d2");
        d2.SetValue(5);
        pn.PlaceList.add(d2);

        DataInteger d3 = new DataInteger();
        d3.SetName("d3");
        d3.SetValue(5);
        pn.PlaceList.add(d3);

        DataInteger d4 = new DataInteger();
        d4.SetName("d4");
        d4.SetValue(5);
        pn.PlaceList.add(d4);

        // data transfer places

        DataTransfer p_tl1 = new DataTransfer();
        p_tl1.SetName("P_TL1");
        p_tl1.Value = new TransferOperation("localhost", "1091", "P_TL");
        pn.PlaceList.add(p_tl1);

        DataTransfer p_tl2 = new DataTransfer();
        p_tl2.SetName("P_TL2");
        p_tl2.Value = new TransferOperation("localhost", "1092", "P_TL");
        pn.PlaceList.add(p_tl2);

        DataTransfer p_tl3 = new DataTransfer();
        p_tl3.SetName("P_TL3");
        p_tl3.Value = new TransferOperation("localhost", "1093", "P_TL");
        pn.PlaceList.add(p_tl3);

        DataTransfer p_tl4 = new DataTransfer();
        p_tl4.SetName("P_TL4");
        p_tl4.Value = new TransferOperation("localhost", "1094", "P_TL");
        pn.PlaceList.add(p_tl4);

        // constant places

        DataFuzzy green = new DataFuzzy();
        green.SetName("green");
        green.SetValue(new Fuzzy(0.0F));
        pn.ConstantPlaceList.add(green);

        DataFuzzy yellow = new DataFuzzy();
        yellow.SetName("yellow");
        yellow.SetValue(new Fuzzy(1.0F));
        pn.ConstantPlaceList.add(yellow);

        DataFuzzy red = new DataFuzzy();
        red.SetName("red");
        red.SetValue(new Fuzzy(-1.0F));
        pn.ConstantPlaceList.add(red);

        //TRANSITIONS

        // t_ini

        PetriTransition tini = new PetriTransition(pn);
        tini.TransitionName = "t_ini";
        tini.InputPlaceName.add("ini");

        GuardMapping grdini = new GuardMapping();

        grdini.condition = new Condition(tini, "ini", TransitionCondition.NotNull);
        grdini.Activations.add(new Activation(tini, "red", TransitionOperation.SendOverNetwork, "P_TL1"));
        grdini.Activations.add(new Activation(tini, "red", TransitionOperation.SendOverNetwork, "P_TL2"));
        grdini.Activations.add(new Activation(tini, "red", TransitionOperation.SendOverNetwork, "P_TL3"));
        grdini.Activations.add(new Activation(tini, "red", TransitionOperation.SendOverNetwork, "P_TL4"));

        tini.GuardMappingList.add(grdini);
        tini.Delay = 0;
        pn.Transitions.add(tini);

        // t1

        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "t1";
        t1.InputPlaceName.add("r1r2r3r4");

        ArrayList<PlaceNameWithWeight> input_t1 = new ArrayList<>();
        input_t1.add(new PlaceNameWithWeight("r1r2r3r4",1.0F));

        ArrayList<String> output_t1 = new ArrayList<>();
        output_t1.add("g1r2r3r4");

        GuardMapping grd1 = new GuardMapping();
        grd1.condition = new Condition(t1, "r1r2r3r4", TransitionCondition.NotNull);
        grd1.Activations.add(new Activation(t1, flrsMove(), input_t1, TransitionOperation.FLRS, output_t1));
        grd1.Activations.add(new Activation(t1, "green", TransitionOperation.SendOverNetwork, "P_TL1"));

        t1.GuardMappingList.add(grd1);
        t1.Delay = 5; //ticks
        pn.Transitions.add(t1);

        // t2

        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "t2";
        t2.InputPlaceName.add("g1r2r3r4");
        t2.InputPlaceName.add("d1");

        ArrayList<PlaceNameWithWeight> input_t2 = new ArrayList<>();
        input_t2.add(new PlaceNameWithWeight("g1r2r3r4",1.0F));

        ArrayList<String> output_t2 = new ArrayList<>();
        output_t2.add("y1r2r3r4");

        GuardMapping grd2 = new GuardMapping();
        Condition c1 = new Condition(t2, "g1r2r3r4", TransitionCondition.NotNull);
        Condition c2 = new Condition(t2, "d1", TransitionCondition.NotNull);
        c1.SetNextCondition(LogicConnector.AND, c2);
        grd2.condition = c1;

        grd2.Activations.add(new Activation(t2, flrsMove(), input_t2, TransitionOperation.FLRS, output_t2));
        grd2.Activations.add(new Activation(t2, "yellow", TransitionOperation.SendOverNetwork, "P_TL1"));
        grd2.Activations.add(new Activation(t2, "d1", TransitionOperation.Move, "d1"));
        grd2.Activations.add(new Activation(t2, "d1", TransitionOperation.DynamicDelay, ""));

        t2.GuardMappingList.add(grd2);
        t2.Delay = 5;
        pn.Transitions.add(t2);

        // t3

        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "t3";
        t3.InputPlaceName.add("y1r2r3r4");

        GuardMapping grd3 = new GuardMapping();
        grd3.condition = new Condition(t3, "y1r2r3r4", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t3 = new ArrayList<>();
        input_t3.add(new PlaceNameWithWeight("y1r2r3r4",1.0F));

        ArrayList<String> output_t3 = new ArrayList<>();
        output_t3.add("r1g2r3r4");

        grd3.Activations.add(new Activation(t3,flrsMove(),input_t3,TransitionOperation.FLRS,output_t3));
        grd3.Activations.add(new Activation(t3, "red",TransitionOperation.SendOverNetwork, "P_TL1"));
        grd3.Activations.add(new Activation(t3, "green", TransitionOperation.SendOverNetwork, "P_TL2"));

        t3.GuardMappingList.add(grd3);
        t3.Delay = 5; //ticks
        pn.Transitions.add(t3);

        // t4

        PetriTransition t4 = new PetriTransition(pn);
        t4.TransitionName = "t4";
        t4.InputPlaceName.add("r1g2r3r4");
        t4.InputPlaceName.add("d2");

        GuardMapping grd4 = new GuardMapping();
        Condition c3 = new Condition(t4, "r1g2r3r4", TransitionCondition.NotNull);
        Condition c4 = new Condition(t4, "d2", TransitionCondition.NotNull);
        c3.SetNextCondition(LogicConnector.AND, c4);
        grd4.condition = c3;

        ArrayList<PlaceNameWithWeight> input_t4 = new ArrayList<>();
        input_t4.add(new PlaceNameWithWeight("r1g2r3r4",1.0F));

        ArrayList<String> output_t4 = new ArrayList<>();
        output_t4.add("r1y2r3r4");

        grd4.Activations.add(new Activation(t4,flrsMove(),input_t4,TransitionOperation.FLRS,output_t4));
        grd4.Activations.add(new Activation(t4, "d2", TransitionOperation.Move, "d2"));
        grd4.Activations.add(new Activation(t4, "yellow", TransitionOperation.SendOverNetwork, "P_TL2"));
        grd4.Activations.add(new Activation(t4, "d2", TransitionOperation.DynamicDelay, ""));

        t4.GuardMappingList.add(grd4);
        t4.Delay = 5;
        pn.Transitions.add(t4);

        // t5

        PetriTransition t5 = new PetriTransition(pn);
        t5.TransitionName = "t5";
        t5.InputPlaceName.add("r1y2r3r4");

        GuardMapping grd5 = new GuardMapping();
        grd5.condition = new Condition(t5, "r1y2r3r4", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t5 = new ArrayList<>();
        input_t5.add(new PlaceNameWithWeight("r1y2r3r4",1.0F));

        ArrayList<String> output_t5 = new ArrayList<>();
        output_t5.add("r1r2g3r4");

        grd5.Activations.add(new Activation(t5,flrsMove(),input_t5,TransitionOperation.FLRS,output_t5));
        grd5.Activations.add(new Activation(t5, "red", TransitionOperation.SendOverNetwork, "P_TL2"));
        grd5.Activations.add(new Activation(t5, "green", TransitionOperation.SendOverNetwork, "P_TL3"));

        t5.GuardMappingList.add(grd5);
        t5.Delay = 5;
        pn.Transitions.add(t5);

        // t6

        PetriTransition t6 = new PetriTransition(pn);
        t6.TransitionName = "t6";
        t6.InputPlaceName.add("r1r2g3r4");
        t6.InputPlaceName.add("d3");

        GuardMapping grd6 = new GuardMapping();
        Condition c5 = new Condition(t6,"r1r2g3r4", TransitionCondition.NotNull);
        Condition c6 = new Condition(t6, "d3", TransitionCondition.NotNull);
        c5.SetNextCondition(LogicConnector.AND, c6);
        grd6.condition = c5;

        ArrayList<PlaceNameWithWeight> input_t6 = new ArrayList<>();
        input_t6.add(new PlaceNameWithWeight("r1r2g3r4",1.0F));

        ArrayList<String> output_t6 = new ArrayList<>();
        output_t6.add("r1r2y3r4");

        grd6.Activations.add(new Activation(t6, flrsMove(), input_t6, TransitionOperation.FLRS, output_t6));
        grd6.Activations.add(new Activation(t6, "yellow", TransitionOperation.SendOverNetwork, "P_TL3"));
        grd6.Activations.add(new Activation(t6, "d3", TransitionOperation.Move, "d3"));
        grd6.Activations.add(new Activation(t6, "d3", TransitionOperation.DynamicDelay, ""));

        t6.GuardMappingList.add(grd6);
        t6.Delay = 5;
        pn.Transitions.add(t6);

        // t7

        PetriTransition t7 = new PetriTransition(pn);
        t7.TransitionName = "t7";
        t7.InputPlaceName.add("r1r2y3r4");

        GuardMapping grd7 = new GuardMapping();
        grd7.condition = new Condition(t7, "r1r2y3r4", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t7 = new ArrayList<>();
        input_t7.add(new PlaceNameWithWeight("r1r2y3r4",1.0F));

        ArrayList<String> output_t7 = new ArrayList<>();
        output_t7.add("r1r2r3g4");

        grd7.Activations.add(new Activation(t7, flrsMove(), input_t7, TransitionOperation.FLRS, output_t7));
        grd7.Activations.add(new Activation(t7, "red", TransitionOperation.SendOverNetwork, "P_TL3"));
        grd7.Activations.add(new Activation(t7,"green",TransitionOperation.SendOverNetwork,"P_TL4"));

        t7.GuardMappingList.add(grd7);
        t7.Delay = 5;
        pn.Transitions.add(t7);

        // t8

        PetriTransition t8 = new PetriTransition(pn);
        t8.TransitionName = "t8";
        t8.InputPlaceName.add("r1r2r3g4");
        t8.InputPlaceName.add("d4");

        GuardMapping grd8 = new GuardMapping();
        Condition c7 = new Condition(t8, "r1r2r3g4", TransitionCondition.NotNull);
        Condition c8 = new Condition(t8, "d4", TransitionCondition.NotNull);
        c7.SetNextCondition(LogicConnector.AND, c8);
        grd8.condition = c7;

        ArrayList<PlaceNameWithWeight> input_t8 = new ArrayList<>();
        input_t8.add(new PlaceNameWithWeight("r1r2r3g4",1.0F));

        ArrayList<String> output_t8 = new ArrayList<>();
        output_t8.add("r1r2r3y4");

        grd8.Activations.add(new Activation(t8, flrsMove(), input_t8, TransitionOperation.FLRS, output_t8));
        grd8.Activations.add(new Activation(t8, "yellow", TransitionOperation.SendOverNetwork, "P_TL4"));
        grd8.Activations.add(new Activation(t8, "d4", TransitionOperation.Move, "d4"));
        grd8.Activations.add(new Activation(t8, "d4", TransitionOperation.DynamicDelay, ""));

        t8.GuardMappingList.add(grd8);
        t8.Delay = 5;
        pn.Transitions.add(t8);

        // t9

        PetriTransition t9 = new PetriTransition(pn);
        t9.TransitionName = "t9";
        t9.InputPlaceName.add("r1r2r3y4");

        GuardMapping grd9 = new GuardMapping();
        grd9.condition = new Condition(t9, "r1r2r3y4", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t9 = new ArrayList<>();
        input_t9.add(new PlaceNameWithWeight("r1r2r3y4",1.0F));

        ArrayList<String> output_t9 = new ArrayList<>();
        output_t9.add("r1r2r3r4");

        grd9.Activations.add(new Activation(t9, flrsMove(), input_t9, TransitionOperation.FLRS, output_t9));
        grd9.Activations.add(new Activation(t9, "red", TransitionOperation.SendOverNetwork, "P_TL4"));

        t9.GuardMappingList.add(grd9);
        t9.Delay = 5;
        pn.Transitions.add(t9);

        //frame

        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}
