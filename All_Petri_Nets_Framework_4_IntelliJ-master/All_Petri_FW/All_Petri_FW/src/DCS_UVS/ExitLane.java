package DCS_UVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataOnly.FLRS;
import DataOnly.FV;
import DataOnly.PlaceNameWithWeight;
import Enumerations.FZ;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

import java.util.ArrayList;

public class ExitLane {
    public static void main(String[] args) {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "ExitLane";
        pn.NetworkPort = 1081;

        // 1D FLRS Move Table
        FLRS flrsMove = new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL));

        //places

        DataFuzzy P_o = new DataFuzzy();
        P_o.SetName("P_o");
        pn.PlaceList.add(P_o);

        DataFuzzy P_exit = new DataFuzzy();
        P_exit.SetName("P_exit");
        pn.PlaceList.add(P_exit);

        // transitions

        PetriTransition t_l = new PetriTransition(pn);
        t_l.TransitionName = "t_l";
        t_l.InputPlaceName.add("P_o");

        ArrayList<PlaceNameWithWeight> input_t_l = new ArrayList<>();
        input_t_l.add(new PlaceNameWithWeight("P_o",1.0F));
        ArrayList<String> output_t_l = new ArrayList<>();
        output_t_l.add("P_exit");

        GuardMapping g = new GuardMapping();
        g.condition = new Condition(t_l, "P_o", TransitionCondition.NotNull);
        g.Activations.add(new Activation(t_l,flrsMove, input_t_l, TransitionOperation.PopElementWithoutTarget, output_t_l));
        t_l.GuardMappingList.add(g);
        t_l.Delay = 0;

        pn.Transitions.add(t_l);

        //build frame

        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}
