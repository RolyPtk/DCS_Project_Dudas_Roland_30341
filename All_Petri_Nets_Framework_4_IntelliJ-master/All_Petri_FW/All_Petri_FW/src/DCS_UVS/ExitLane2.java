package DCS_UVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataObjects.DataTransfer;
import DataOnly.FLRS;
import DataOnly.FV;
import DataOnly.PlaceNameWithWeight;
import DataOnly.TransferOperation;
import Enumerations.FZ;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;

import java.util.ArrayList;

public class ExitLane2 {
    public static void main(String[] args) {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "ExitLane 2";
        pn.NetworkPort = 1083;

        // flrs move
        FLRS flrsMove = new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL));

        // Places

        DataFuzzy p_o = new DataFuzzy();
        p_o.SetName("P_o");
        pn.PlaceList.add(p_o);

        DataTransfer p_exit2 = new DataTransfer();
        p_exit2.SetName("P_exit2");
        p_exit2.Value = new TransferOperation("localhost","1084","P_i1");
        pn.PlaceList.add(p_exit2);

        //Transitions

        //t1

        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "t1";
        t1.InputPlaceName.add("P_o");

        GuardMapping grd1 = new GuardMapping();
        grd1.condition = new Condition(t1, "P_o", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t1 = new ArrayList<>();
        input_t1.add(new PlaceNameWithWeight("P_o", 1.0F));

        ArrayList<String> output_t1 = new ArrayList<>();
        output_t1.add("P_exit2");

        //flrs si sendOverNetwork nu pot exista in acelasi activation thingy
        grd1.Activations.add(new Activation(t1, flrsMove, input_t1, TransitionOperation.FLRS, output_t1));
        grd1.Activations.add(new Activation(t1, "P_o", TransitionOperation.SendOverNetwork, "P_exit2"));

        t1.GuardMappingList.add(grd1);
        t1.Delay = 0;
        pn.Transitions.add(t1);

        // frame

        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}
