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

public class IntersectionModel {
    public static void main(String[] args) {

        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Intersection";
        pn.NetworkPort = 1080;

        FLRS flrs_plus = new FLRS(
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM),new FV(FZ.ZR),
                new FV(FZ.NL), new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM),
                new FV(FZ.NL), new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL),
                new FV(FZ.NM), new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),
                new FV(FZ.ZR), new FV(FZ.PM), new FV(FZ.PL), new FV(FZ.PL),	new FV(FZ.PL));

        // places

        DataFuzzy P_i1 = new DataFuzzy();
        P_i1.SetName("P_i1");
        pn.PlaceList.add(P_i1);

        DataFuzzy P_i2 = new DataFuzzy();
        P_i2.SetName("P_i2");
        pn.PlaceList.add(P_i2);

        DataFuzzy P_i3 = new DataFuzzy();
        P_i3.SetName("P_i3");
        pn.PlaceList.add(P_i3);

        DataFuzzy P_i4 = new DataFuzzy();
        P_i4.SetName("P_i4");
        pn.PlaceList.add(P_i4);

        DataFuzzy p12 = new DataFuzzy();
        p12.SetName("P12");
        pn.PlaceList.add(p12);

        DataFuzzy p34 = new DataFuzzy();
        p34.SetName("P34");
        pn.PlaceList.add(p34);

        DataFuzzy p_i = new DataFuzzy();
        p_i.SetName("P_I");
        pn.PlaceList.add(p_i);

        for(int i = 1; i <= 4; i++){
            DataFuzzy p_o = new DataFuzzy();
            p_o.SetName("P_0"+i);
            pn.PlaceList.add(p_o);
        }

        for(int i = 1; i <= 4; i++){
            DataTransfer p_out = new DataTransfer();
            p_out.SetName("P_out"+i);
            p_out.Value = new TransferOperation("localhost","1081","P_o");
            pn.PlaceList.add(p_out);
        }

        // constants

        DataFuzzy const025 = new DataFuzzy();
        const025.SetName("Const025");
        const025.SetValue(new Fuzzy(0.25F));
        pn.ConstantPlaceList.add(const025);

        DataFuzzy const05 = new DataFuzzy();
        const05.SetName("Const05");
        const05.SetValue(new Fuzzy(0.5F));
        pn.ConstantPlaceList.add(const05);

        DataFuzzy const012 = new DataFuzzy();
        const012.SetName("Const012");
        const012.SetValue(new Fuzzy(0.12F));
        pn.ConstantPlaceList.add(const012);

        //transitions

        //t1
        PetriTransition t1 = new PetriTransition(pn);
        t1.TransitionName = "t1";
        t1.InputPlaceName.add("P_i1");
        t1.InputPlaceName.add("P_i2");

        Condition c1 = new Condition(t1,"P_i1", TransitionCondition.NotNull);
        Condition c2 = new Condition(t1,"P_i2",TransitionCondition.NotNull);
        c2.SetNextCondition(LogicConnector.AND, c1);

        GuardMapping grd1 = new GuardMapping();
        grd1.condition = c2;

        ArrayList<PlaceNameWithWeight> input_t1 = new ArrayList<>();
        input_t1.add(new PlaceNameWithWeight("P_i1",1.0F));
        input_t1.add(new PlaceNameWithWeight("P_i2",1.0F));

        ArrayList<String> output_t1 = new ArrayList<>();
        output_t1.add("P12");

        grd1.Activations.add(new Activation(t1,flrs_plus, input_t1, TransitionOperation.FLRS, output_t1));

        t1.GuardMappingList.add(grd1);
        t1.Delay = 0;
        pn.Transitions.add(t1);

        // t2
        PetriTransition t2 = new PetriTransition(pn);
        t2.TransitionName = "t2";
        t2.InputPlaceName.add("P_i3");
        t2.InputPlaceName.add("P_i4");

        Condition c3 = new Condition(t2,"P_i3", TransitionCondition.NotNull);
        Condition c4 = new Condition(t2,"P_i4",TransitionCondition.NotNull);
        c3.SetNextCondition(LogicConnector.AND, c4);

        GuardMapping grd2 = new GuardMapping();
        grd2.condition = c3;

        ArrayList<PlaceNameWithWeight> input_t2 = new ArrayList<>();
        input_t2.add(new PlaceNameWithWeight("P_i3",1.0F));
        input_t2.add(new PlaceNameWithWeight("P_i4",1.0F));

        ArrayList<String> output_t2 = new ArrayList<>();
        output_t2.add("P34");

        grd2.Activations.add(new Activation(t2,flrs_plus, input_t2, TransitionOperation.FLRS,output_t2));

        t2.GuardMappingList.add(grd2);
        t2.Delay = 0;
        pn.Transitions.add(t2);

        // t3

        PetriTransition t3 = new PetriTransition(pn);
        t3.TransitionName = "t3";
        t3.InputPlaceName.add("P12");
        t3.InputPlaceName.add("P34");

        Condition c5 = new Condition(t3,"P12", TransitionCondition.NotNull);
        Condition c6 = new Condition(t3,"P34",TransitionCondition.NotNull);
        c5.SetNextCondition(LogicConnector.AND, c6);

        GuardMapping grd3 = new GuardMapping();
        grd3.condition = c5;

        ArrayList<PlaceNameWithWeight> input_t3 = new ArrayList<>();
        input_t3.add(new PlaceNameWithWeight("P12",1.0F));
        input_t3.add(new PlaceNameWithWeight("P34",1.0F));

        ArrayList<String> output_t3 = new ArrayList<>();
        output_t3.add("P_I");

        grd3.Activations.add(new Activation(t3,flrs_plus, input_t3, TransitionOperation.FLRS,output_t3));

        t3.GuardMappingList.add(grd3);
        t3.Delay = 0;
        pn.Transitions.add(t3);

        // ts
        PetriTransition ts = new PetriTransition(pn);
        ts.TransitionName = "t_s";
        ts.InputPlaceName.add("P_I");

        GuardMapping grds = new GuardMapping();
        grds.condition = new Condition(ts,"P_I", TransitionCondition.NotNull);

        ArrayList<PlaceNameWithWeight> input_ts1 = new ArrayList<>();
        input_ts1.add(new PlaceNameWithWeight("P_I",1.0F));
        input_ts1.add(new PlaceNameWithWeight("Const025",0.25F));
        grds.Activations.add(new Activation(input_ts1,TransitionOperation.Prod_Fuzzy,"P_01",ts));

        ArrayList<PlaceNameWithWeight> input_ts2 = new ArrayList<>();
        input_ts2.add(new PlaceNameWithWeight("P_I",1.0F));
        input_ts2.add(new PlaceNameWithWeight("Const05",0.50F));
        grds.Activations.add(new Activation(input_ts2, TransitionOperation.Prod_Fuzzy, "P_02", ts));

        ArrayList<PlaceNameWithWeight> input_ts3 = new ArrayList<>();
        input_ts3.add(new PlaceNameWithWeight("P_I",1.0F));
        input_ts3.add(new PlaceNameWithWeight("Const012",0.12F));
        grds.Activations.add(new Activation(input_ts3, TransitionOperation.Prod_Fuzzy, "P_03", ts));

        ArrayList<PlaceNameWithWeight> input_ts4 = new ArrayList<>();
        input_ts4.add(new PlaceNameWithWeight("P_I",1.0F));
        input_ts4.add(new PlaceNameWithWeight("Const012",0.12F));
        grds.Activations.add(new Activation(input_ts4, TransitionOperation.Prod_Fuzzy, "P_04", ts));

        ts.GuardMappingList.add(grds);
        ts.Delay = 0;
        pn.Transitions.add(ts);

        //tout

        for(int i = 1; i <= 4; i++) {

            PetriTransition tout = new PetriTransition(pn);
            GuardMapping grdout = new GuardMapping();
            tout.TransitionName = "t_out" + i;
            tout.InputPlaceName.add("P_0"+i);

            grdout.condition = new Condition(tout,"P_0" + i, TransitionCondition.NotNull,"P_out" + i);

            grdout.Activations.add(new Activation(tout, "P_0", TransitionOperation.SendOverNetwork, "P_out" + i));

            tout.GuardMappingList.add(grdout);
            tout.Delay = 0;
            pn.Transitions.add(tout);
        }

        //frame

        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}
