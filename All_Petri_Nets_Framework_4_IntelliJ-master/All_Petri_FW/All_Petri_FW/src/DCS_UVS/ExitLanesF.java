package DCS_UVS;

import java.util.ArrayList;
import Components.Activation;
import Components.Condition;
import Components.GuardMapping;
import Components.PetriNet;
import Components.PetriNetWindow;
import Components.PetriTransition;
import DataObjects.DataFuzzy;
import DataOnly.FLRS;
import DataOnly.FV;
import DataOnly.PlaceNameWithWeight;
import Enumerations.FZ;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

public class ExitLanesF {

    public static void main(String[] args) {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Exit Lanes";
        pn.NetworkPort = 1100;

        FLRS flrsMove = new FLRS(
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL)
        );

        for (int k = 1; k <= 4; k++) {
            DataFuzzy in = new DataFuzzy();
            in.SetName("P_o" + k);
            pn.PlaceList.add(in);

            DataFuzzy exit = new DataFuzzy();
            exit.SetName("P_Exit" + k);
            pn.PlaceList.add(exit);

            PetriTransition t = new PetriTransition(pn);
            t.TransitionName = "t_" + k;
            t.InputPlaceName.add("P_o" + k);

            GuardMapping grd = new GuardMapping();
            grd.condition = new Condition(t, "P_o" + k, TransitionCondition.NotNull);

            ArrayList<PlaceNameWithWeight> input = new ArrayList<>();
            input.add(new PlaceNameWithWeight("P_o" + k, 1F));
            ArrayList<String> output = new ArrayList<>();
            output.add("P_Exit" + k);

            grd.Activations.add(new Activation(t, flrsMove, input, TransitionOperation.FLRS, output));
            t.GuardMappingList.add(grd);
            t.Delay = 0;
            pn.Transitions.add(t);
        }

        System.out.println("Exit Lanes started on port 1100 \n ------------------------------");
        pn.Delay = 1000;

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}