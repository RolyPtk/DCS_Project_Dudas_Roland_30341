package DCS_UVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataOnly.FLRS;
import DataOnly.FV;
import DataOnly.PlaceNameWithWeight;
import Enumerations.FZ;
import Enumerations.LogicConnector;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

import java.util.ArrayList;

public class EntranceLane2 {
    public static void main(String[] args) {
        PetriNet pn = new PetriNet();
        pn.NetworkPort = 1092;
        pn.PetriNetName = "Lane2";

        //flrs move

        FLRS flrs_plus = new FLRS(
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM),new FV(FZ.ZR),
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),
                new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),
                new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),	new FV(FZ.PL));

        FLRS flrsMove = new FLRS(
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),new FV(FZ.PL));


        // Places

        DataFuzzy p_r = new DataFuzzy();
        p_r.SetName("P_R");
        pn.PlaceList.add(p_r);

        DataFuzzy p_st = new DataFuzzy();
        p_st.SetName("P_ST");
        pn.PlaceList.add(p_st);

        DataFuzzy lane2 = new DataFuzzy();
        lane2.SetName("Lane2");
        pn.PlaceList.add(lane2);

        DataFuzzy lane2_cont = new DataFuzzy();
        lane2_cont.SetName("Lane 2");
        pn.PlaceList.add(lane2_cont);

        DataFuzzy p_tl = new DataFuzzy();
        p_tl.SetName("P_TL");
        p_tl.Printable = true;
        //p_tl.SetValue(new Fuzzy(0.0F));
        pn.PlaceList.add(p_tl);

        DataFuzzy p_out = new DataFuzzy();
        p_out.SetName("P_out");
        pn.PlaceList.add(p_out);

        // Transitions

        //t1
        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "t1";
        t1.InputPlaceName.add("P_R");
        t1.InputPlaceName.add("P_ST");

        GuardMapping grd1 = new GuardMapping();

        Condition c1 = new Condition(t1, "P_R", TransitionCondition.NotNull);
        Condition c2 = new Condition(t1, "P_ST", TransitionCondition.NotNull);
        c1.SetNextCondition(LogicConnector.AND, c2);

        grd1.condition = c1;

        ArrayList<PlaceNameWithWeight> input_t1 = new ArrayList<>();
        input_t1.add(new PlaceNameWithWeight("P_R",1.0F));
        input_t1.add(new PlaceNameWithWeight("P_ST", 1.0F));

        ArrayList<String> output_t1 = new ArrayList<>();
        output_t1.add("Lane2");

        grd1.Activations.add(new Activation(t1 , flrs_plus, input_t1, TransitionOperation.FLRS, output_t1));

        t1.GuardMappingList.add(grd1);
        t1.Delay = 0;
        pn.Transitions.add(t1);


        //t2

        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "t2";
        t2.InputPlaceName.add("Lane2");

        GuardMapping grd2 = new GuardMapping();

        grd2.condition = new Condition(t2, "Lane2", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t2 = new ArrayList<>();
        input_t2.add(new PlaceNameWithWeight("Lane2", 1.0F));

        ArrayList<String> output_t2 = new ArrayList<>();
        output_t2.add("Lane 2");

        grd2.Activations.add(new Activation(t2, flrsMove, input_t2 , TransitionOperation.FLRS, output_t2));

        t2.GuardMappingList.add(grd2);
        t2.Delay = 0;
        pn.Transitions.add(t2);

        // t3

        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "t3";
        t3.InputPlaceName.add("Lane 2");
        t3.InputPlaceName.add("P_TL");

        GuardMapping grd3 = new GuardMapping();

        Condition c3 = new Condition(t3,"Lane 2", TransitionCondition.NotNull);
        Condition c4 = new Condition(t3, "P_TL", TransitionCondition.NotNull);
        c3.SetNextCondition(LogicConnector.AND,c4);

        grd3.condition = c3;

        ArrayList<PlaceNameWithWeight> input_t3 = new ArrayList<>();

        input_t3.add(new PlaceNameWithWeight("P_TL", 1.0F));

        ArrayList<String> output_t3 = new ArrayList<>();
        output_t3.add("P_TL");

        grd3.Activations.add(new Activation(t3, flrsMove, input_t3, TransitionOperation.FLRS, output_t3));
        grd3.Activations.add(new Activation(t3, "Lane 2", TransitionOperation.SendOverNetwork, "P_TL"));

        t3.GuardMappingList.add(grd3);
        t3.Delay = 0;

        pn.Transitions.add(t3);

        // build frame

        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}
