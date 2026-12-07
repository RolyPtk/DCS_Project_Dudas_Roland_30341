package DCS_UVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataObjects.DataTransfer;
import DataOnly.TransferOperation;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

public class AlleyST {
    public static void main(String[] args) {

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "AlleyST";
        pn.NetworkPort = 1085;

        // Places

        DataFuzzy p_i = new DataFuzzy();
        p_i.SetName("P_i");
        pn.PlaceList.add(p_i);

        DataTransfer p_out = new DataTransfer();
        p_out.SetName("P_out");
        p_out.Value = new TransferOperation("localhost","1092","P_ST");
        pn.PlaceList.add(p_out);

        // Transitions

        //t_send

        PetriTransition t_send = new PetriTransition(pn);
        t_send.TransitionName = "t_send";
        t_send.InputPlaceName.add("P_i");

        GuardMapping grd_send = new GuardMapping();

        grd_send.condition = new Condition(t_send, "P_i", TransitionCondition.NotNull);

        grd_send.Activations.add(new Activation(t_send, "P_i", TransitionOperation.SendOverNetwork, "P_out"));

        t_send.GuardMappingList.add(grd_send);
        t_send.Delay = 0;
        pn.Transitions.add(t_send);

        // frame

        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}
