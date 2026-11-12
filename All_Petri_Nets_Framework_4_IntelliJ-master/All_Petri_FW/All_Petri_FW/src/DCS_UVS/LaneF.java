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

public class LaneF {

    // 1x1 FLRS Move table
    static FLRS flrsMove() {
        return new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL));
    }

    static PetriTransition flrsMoveTransition(PetriNet pn, String name, String in, String out) {
        PetriTransition t = new PetriTransition(pn);
        t.TransitionName = name;
        t.InputPlaceName.add(in);

        GuardMapping grd = new GuardMapping();
        grd.condition = new Condition(t, in, TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input = new ArrayList<>();
        input.add(new PlaceNameWithWeight(in, 1F));
        ArrayList<String> output = new ArrayList<>();
        output.add(out);

        grd.Activations.add(new Activation(t, flrsMove(), input, TransitionOperation.FLRS, output));
        t.GuardMappingList.add(grd);
        t.Delay = 0;
        pn.Transitions.add(t);
        return t;
    }

    public static void main(String[] args) {
        int lane = (args.length > 0) ? Integer.parseInt(args[0]) : 1; // 1..4

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Lane " + lane;
        pn.NetworkPort = 1090 + lane;

        DataFuzzy pi = new DataFuzzy();
        pi.SetName("P_i");
        pn.PlaceList.add(pi);

        DataFuzzy pl = new DataFuzzy();
        pl.SetName("P_l");
        pn.PlaceList.add(pl);

        DataFuzzy lane2 = new DataFuzzy();
        lane2.SetName("lane2");
        pn.PlaceList.add(lane2);

        // P_TL starts non-null (0.25F) and is preserved by t_out so it never becomes null
        DataFuzzy ptl = new DataFuzzy();
        ptl.SetName("P_TL");
        ptl.SetValue(new Fuzzy(0.25F));
        pn.PlaceList.add(ptl);

        // Transfer place sending to Intersection (port 1080, place P_i1..P_i4)
        DataTransfer pout = new DataTransfer();
        pout.SetName("Pout");
        pout.Value = new TransferOperation("localhost", "1080", "P_i" + lane);
        pn.PlaceList.add(pout);

        // Constant 0F in ConstantPlaceList to reject 0.0F tokens in P_TL
        DataFuzzy zero = new DataFuzzy();
        zero.SetName("zero");
        zero.SetValue(new Fuzzy(0F));
        zero.Printable = false;
        pn.ConstantPlaceList.add(zero);

        flrsMoveTransition(pn, "t_in", "P_i", "P_l");
        flrsMoveTransition(pn, "t_send", "P_l", "lane2");

        // t_out: fires when P_TL is neither null nor 0F, and preserves P_TL
        PetriTransition tOut = new PetriTransition(pn);
        tOut.TransitionName = "t_out";
        tOut.InputPlaceName.add("lane2");
        tOut.InputPlaceName.add("P_TL");

        Condition c1 = new Condition(tOut, "P_TL", TransitionCondition.NotEqual, "zero");
        Condition c2 = new Condition(tOut, "lane2", TransitionCondition.NotNull);
        c1.SetNextCondition(LogicConnector.AND, c2);

        GuardMapping grdOut = new GuardMapping();
        grdOut.condition = c1;
        grdOut.Activations.add(new Activation(tOut, "lane2", TransitionOperation.SendOverNetwork, "Pout"));
        grdOut.Activations.add(new Activation(tOut, "P_TL", TransitionOperation.Move, "P_TL"));
        tOut.GuardMappingList.add(grdOut);
        tOut.Delay = 0;
        pn.Transitions.add(tOut);

        System.out.println("Lane " + lane + " started \n ------------------------------");
        pn.Delay = 1000;

        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}