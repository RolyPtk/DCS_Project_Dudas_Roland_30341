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

public class EntranceLanes {
    public static void main(String[] args) {
        int lane = (args.length > 0) ? Integer.parseInt(args[0]) : 1; // lanes 1-4
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Lane" + lane;
        pn.NetworkPort = 1090 + lane;

        FLRS flrsMove = new FLRS(new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL));

        // constants

        DataFuzzy green = new DataFuzzy();
        green.SetName("green");
        green.SetValue(new Fuzzy(0.0F));
        green.Printable = false;
        pn.ConstantPlaceList.add(green);

        DataFuzzy yellow = new DataFuzzy();
        yellow.SetName("yellow");
        yellow.SetValue(new Fuzzy(1F));
        yellow.Printable = false;
        pn.ConstantPlaceList.add(yellow);

        DataFuzzy red = new DataFuzzy();
        red.SetName("red");
        red.SetValue(new Fuzzy(-1F));
        red.Printable = false;
        pn.ConstantPlaceList.add(red);

        // places

        DataFuzzy P_i = new DataFuzzy();
        P_i.SetName("P_i");
        pn.PlaceList.add(P_i);

        DataFuzzy P_l = new DataFuzzy();
        P_l.SetName("P_l");
        pn.PlaceList.add(P_l);

        DataFuzzy P_TL = new DataFuzzy();
        P_TL.SetName("P_TL");
        P_TL.Printable = true;
        //P_TL.SetValue(new Fuzzy(0.0F));
        pn.PlaceList.add(P_TL);

        DataFuzzy Lane = new DataFuzzy();
        Lane.SetName("Lane");
        pn.PlaceList.add(Lane);

        //send flow to supervisor
        DataTransfer sendSupervisor = new DataTransfer();
        sendSupervisor.SetName("Supervisor");
        sendSupervisor.Value = new TransferOperation("localhost","1089","f" + lane);
        pn.PlaceList.add(sendSupervisor);

        DataTransfer P_out = new DataTransfer();
        P_out.SetName("P_out");
        P_out.Value = new TransferOperation("localhost","1080","P_i" + lane);
        pn.PlaceList.add(P_out);

        // transitions

        // t_in
        PetriTransition t_in = new PetriTransition(pn);
        t_in.TransitionName = "t_in";
        t_in.InputPlaceName.add("P_i");

        GuardMapping grd = new GuardMapping();
        grd.condition = new Condition(t_in, "P_i", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_t_in = new ArrayList<>();
        input_t_in.add(new PlaceNameWithWeight("P_i",1.0F));
        ArrayList<String> output_t_in = new ArrayList<>();
        output_t_in.add("P_l");

        grd.Activations.add(
                new Activation(t_in, flrsMove, input_t_in , TransitionOperation.FLRS, output_t_in));
        t_in.GuardMappingList.add(grd);

        t_in.Delay = 0; // delay before firing
        pn.Transitions.add(t_in);


        // t_send
        PetriTransition t_send = new PetriTransition(pn);
        t_send.TransitionName = "t_send";
        t_send.InputPlaceName.add("P_l");

        GuardMapping g_send = new GuardMapping();
        g_send.condition = new Condition(t_send, "P_l", TransitionCondition.NotNull);
        ArrayList<PlaceNameWithWeight> input_t_send = new ArrayList<>();
        input_t_send.add(new PlaceNameWithWeight("P_l", 1.0F));
        ArrayList<String> output = new ArrayList<>();
        output.add("Lane");

        g_send.Activations.add(new Activation(t_send, flrsMove, input_t_send, TransitionOperation.FLRS, output));
        g_send.Activations.add(new Activation(t_send,"P_l",TransitionOperation.SendOverNetwork, "Supervisor"));
        t_send.GuardMappingList.add(g_send);
        t_send.Delay = 0;
        pn.Transitions.add(t_send);

        // t_out
        PetriTransition t_out = new PetriTransition(pn);
        t_out.TransitionName = "t_out";
        t_out.InputPlaceName.add("Lane");
        t_out.InputPlaceName.add("P_TL");

        Condition c3 = new Condition(t_out, "P_TL", TransitionCondition.Equal,"green");
        //Condition c3 = new Condition(t_out, "P_TL", TransitionCondition.NotNull);
        Condition c4 = new Condition(t_out, "Lane", TransitionCondition.NotNull);
        c3.SetNextCondition(LogicConnector.AND, c4); //inputs from both Lane and P_TL

        GuardMapping grd_out = new GuardMapping();
        grd_out.condition = c3;

        //System.out.println(P_TL.GetValue() + " vs " + green.GetValue());
        //System.out.println("Valeus equal: " + P_TL.GetValue().equals(green.GetValue()));

        grd_out.Activations.add(
                new Activation(t_out, "Lane", TransitionOperation.SendOverNetwork, "P_out"));

        ArrayList<PlaceNameWithWeight> input_t_out = new ArrayList<>();
        input_t_out.add(new PlaceNameWithWeight("P_TL",1.0F));
        ArrayList<String> output_t_out = new ArrayList<>();
        output_t_out.add("P_TL");

        grd_out.Activations.add(
                new Activation(t_out,flrsMove,input_t_out,TransitionOperation.FLRS, output_t_out));

        t_out.GuardMappingList.add(grd_out);

        t_out.Delay = 0;
        pn.Transitions.add(t_out);

        // buuld frame
        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);

    }
}
