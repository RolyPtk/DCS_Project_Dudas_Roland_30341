package DCS_UVS;

import Components.*;
import DataObjects.DataFuzzy;
import DataObjects.DataInteger;
import DataObjects.DataTransfer;
import DataOnly.Fuzzy;
import DataOnly.PlaceNameWithWeight;
import DataOnly.TransferOperation;
import Enumerations.LogicConnector;
import Enumerations.TransitionCondition;
import Enumerations.TransitionOperation;
import PetriDataPackage.Transition;

import java.util.ArrayList;

public class Supervisor {
    public static void main(String[] args) {
        PetriNet pn = new PetriNet();
        pn.PetriNetName = "Supervisor";
        pn.NetworkPort = 1089;

        // places

        //fuzzy places
        DataFuzzy f1 = new DataFuzzy();
        f1.SetName("f1");
        pn.PlaceList.add(f1);

        DataFuzzy f2 = new DataFuzzy();
        f2.SetName("f2");
        pn.PlaceList.add(f2);

        DataFuzzy f3 = new DataFuzzy();
        f3.SetName("f3");
        pn.PlaceList.add(f3);

        DataFuzzy f4 = new DataFuzzy();
        f4.SetName("f4");
        pn.PlaceList.add(f4);

        //data integers
        DataInteger d1 = new DataInteger();
        d1.SetName("d1");
        pn.PlaceList.add(d1);

        DataInteger d2 = new DataInteger();
        d2.SetName("d2");
        pn.PlaceList.add(d2);

        DataInteger d3 = new DataInteger();
        d3.SetName("d3");
        pn.PlaceList.add(d3);

        DataInteger d4 = new DataInteger();
        d4.SetName("d4");
        pn.PlaceList.add(d4);

        //constants
        DataInteger di8 = new DataInteger();
        di8.SetName("di8");
        di8.Value = 8;
        pn.ConstantPlaceList.add(di8);

        DataInteger di6 = new DataInteger();
        di6.SetName("di6");
        di6.Value = 6;
        pn.ConstantPlaceList.add(di6);

        DataInteger di4 = new DataInteger();
        di4.SetName("di4");
        di4.Value = 4;
        pn.ConstantPlaceList.add(di4);

        DataInteger di5 = new DataInteger();
        di5.SetName("di5");
        di5.Value = 5;
        pn.ConstantPlaceList.add(di5);

        DataInteger di2 = new DataInteger();
        di2.SetName("di2");
        di2.Value = 2;
        pn.ConstantPlaceList.add(di2);

        DataFuzzy df = new DataFuzzy();
        df.SetName("df");
        df.Value = new Fuzzy(1.0F);
        pn.ConstantPlaceList.add(df);

        //data transfers

        DataTransfer op1 = new DataTransfer();
        op1.SetName("op1");
        op1.Value = new TransferOperation("localhost","1086","d1");
        pn.PlaceList.add(op1);

        DataTransfer op2 = new DataTransfer();
        op2.SetName("op2");
        op2.Value = new TransferOperation("localhost","1086","d2");
        pn.PlaceList.add(op2);

        DataTransfer op3 = new DataTransfer();
        op3.SetName("op3");
        op3.Value = new TransferOperation("localhost","1086","d3");
        pn.PlaceList.add(op3);

        DataTransfer op4 = new DataTransfer();
        op4.SetName("op4");
        op4.Value = new TransferOperation("localhost","1086","d4");
        pn.PlaceList.add(op4);

        // transitions

        //t0

        PetriTransition t0 = new PetriTransition(pn);
        t0.SetName("T0");
        t0.InputPlaceName.add("f1");
        t0.InputPlaceName.add("f2");
        t0.InputPlaceName.add("f3");
        t0.InputPlaceName.add("f4");

        //no jam
        Condition a1 = new Condition(t0,"f1", TransitionCondition.NotEqual, "df");
        Condition a2 = new Condition(t0,"f2", TransitionCondition.NotEqual, "df");
        Condition a3 = new Condition(t0,"f3", TransitionCondition.NotEqual, "df");
        Condition a4 = new Condition(t0,"f4", TransitionCondition.NotEqual, "df");
        a1.SetNextCondition(LogicConnector.AND, a2);
        a2.SetNextCondition(LogicConnector.AND, a3);
        a3.SetNextCondition(LogicConnector.AND, a4);

        GuardMapping noJam = new GuardMapping();
        noJam.condition = a1;

        noJam.Activations.add(new Activation(t0,"di5", TransitionOperation.Move, "d1"));
        noJam.Activations.add(new Activation(t0, "di5", TransitionOperation.Move, "d2"));
        noJam.Activations.add(new Activation(t0, "di5", TransitionOperation.Move, "d3"));
        noJam.Activations.add(new Activation(t0, "di5", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(noJam);

        //  ONE LANE

        // 8 4 4 4

        Condition b1 = new Condition(t0, "f1", TransitionCondition.Equal, "df");
        Condition b2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "df");
        Condition b3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "df");
        Condition b4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "df");
        b1.SetNextCondition(LogicConnector.AND,b2);
        b2.SetNextCondition(LogicConnector.AND,b3);
        b3.SetNextCondition(LogicConnector.AND,b4);

        GuardMapping lanef1 = new GuardMapping();
        lanef1.condition = b1;

        lanef1.Activations.add(new Activation(t0,"di8",TransitionOperation.Move,"d1"));
        lanef1.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d2"));
        lanef1.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d3"));
        lanef1.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanef1);

        // 4 8 4 4

        Condition c1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "df");
        Condition c2 = new Condition(t0, "f2", TransitionCondition.Equal, "df");
        Condition c3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "df");
        Condition c4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "df");
        c1.SetNextCondition(LogicConnector.AND, c2);
        c2.SetNextCondition(LogicConnector.AND, c3);
        c3.SetNextCondition(LogicConnector.AND, c4);

        GuardMapping lanef2 = new GuardMapping();
        lanef2.condition = c1;

        lanef2.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d1"));
        lanef2.Activations.add(new Activation(t0, "di8", TransitionOperation.Move, "d2"));
        lanef2.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d3"));
        lanef2.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanef2);

        // 4 4 8 4

        Condition e1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "df");
        Condition e2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "df");
        Condition e3 = new Condition(t0, "f3", TransitionCondition.Equal, "df");
        Condition e4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "df");
        e1.SetNextCondition(LogicConnector.AND, e2);
        e2.SetNextCondition(LogicConnector.AND, e3);
        e3.SetNextCondition(LogicConnector.AND, e4);

        GuardMapping lanef3 = new GuardMapping();
        lanef3.condition = e1;

        lanef3.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d1"));
        lanef3.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d2"));
        lanef3.Activations.add(new Activation(t0, "di8", TransitionOperation.Move, "d3"));
        lanef3.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanef3);

        // 4 4 4 8

        Condition g1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "df");
        Condition g2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "df");
        Condition g3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "df");
        Condition g4 = new Condition(t0, "f4", TransitionCondition.Equal, "df");
        g1.SetNextCondition(LogicConnector.AND, g2);
        g2.SetNextCondition(LogicConnector.AND, g3);
        g3.SetNextCondition(LogicConnector.AND, g4);

        GuardMapping lanef4 = new GuardMapping();
        lanef4.condition = g1;

        lanef4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d1"));
        lanef4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d2"));
        lanef4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d3"));
        lanef4.Activations.add(new Activation(t0, "di8", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanef4);

        //  TWO LANES

        // 6 6 4 4  (f1, f2)

        Condition h1 = new Condition(t0, "f1", TransitionCondition.Equal, "df");
        Condition h2 = new Condition(t0, "f2", TransitionCondition.Equal, "df");
        Condition h3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "df");
        Condition h4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "df");
        h1.SetNextCondition(LogicConnector.AND, h2);
        h2.SetNextCondition(LogicConnector.AND, h3);
        h3.SetNextCondition(LogicConnector.AND, h4);

        GuardMapping lanesf1f2 = new GuardMapping();
        lanesf1f2.condition = h1;

        lanesf1f2.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d1"));
        lanesf1f2.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d2"));
        lanesf1f2.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d3"));
        lanesf1f2.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf1f2);

        // 4 6 6 4  (f2, f3)

        Condition i1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "df");
        Condition i2 = new Condition(t0, "f2", TransitionCondition.Equal, "df");
        Condition i3 = new Condition(t0, "f3", TransitionCondition.Equal, "df");
        Condition i4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "df");
        i1.SetNextCondition(LogicConnector.AND, i2);
        i2.SetNextCondition(LogicConnector.AND, i3);
        i3.SetNextCondition(LogicConnector.AND, i4);

        GuardMapping lanesf2f3 = new GuardMapping();
        lanesf2f3.condition = i1;

        lanesf2f3.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d1"));
        lanesf2f3.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d2"));
        lanesf2f3.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d3"));
        lanesf2f3.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf2f3);

        // 4 4 6 6  (f3, f4)

        Condition j1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "df");
        Condition j2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "df");
        Condition j3 = new Condition(t0, "f3", TransitionCondition.Equal, "df");
        Condition j4 = new Condition(t0, "f4", TransitionCondition.Equal, "df");
        j1.SetNextCondition(LogicConnector.AND, j2);
        j2.SetNextCondition(LogicConnector.AND, j3);
        j3.SetNextCondition(LogicConnector.AND, j4);

        GuardMapping lanesf3f4 = new GuardMapping();
        lanesf3f4.condition = j1;

        lanesf3f4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d1"));
        lanesf3f4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d2"));
        lanesf3f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d3"));
        lanesf3f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf3f4);

        // 6 4 4 6  (f1, f4)

        Condition k1 = new Condition(t0, "f1", TransitionCondition.Equal, "df");
        Condition k2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "df");
        Condition k3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "df");
        Condition k4 = new Condition(t0, "f4", TransitionCondition.Equal, "df");
        k1.SetNextCondition(LogicConnector.AND, k2);
        k2.SetNextCondition(LogicConnector.AND, k3);
        k3.SetNextCondition(LogicConnector.AND, k4);

        GuardMapping lanesf1f4 = new GuardMapping();
        lanesf1f4.condition = k1;

        lanesf1f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d1"));
        lanesf1f4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d2"));
        lanesf1f4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d3"));
        lanesf1f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf1f4);

        // 4 6 4 6  (f2, f4)

        Condition l1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "df");
        Condition l2 = new Condition(t0, "f2", TransitionCondition.Equal, "df");
        Condition l3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "df");
        Condition l4 = new Condition(t0, "f4", TransitionCondition.Equal, "df");
        l1.SetNextCondition(LogicConnector.AND, l2);
        l2.SetNextCondition(LogicConnector.AND, l3);
        l3.SetNextCondition(LogicConnector.AND, l4);

        GuardMapping lanesf2f4 = new GuardMapping();
        lanesf2f4.condition = l1;

        lanesf2f4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d1"));
        lanesf2f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d2"));
        lanesf2f4.Activations.add(new Activation(t0, "di4", TransitionOperation.Move, "d3"));
        lanesf2f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf2f4);

        //  THREE LANES

        // 6 6 6 2  (f1, f2, f3)

        Condition m1 = new Condition(t0, "f1", TransitionCondition.Equal, "df");
        Condition m2 = new Condition(t0, "f2", TransitionCondition.Equal, "df");
        Condition m3 = new Condition(t0, "f3", TransitionCondition.Equal, "df");
        Condition m4 = new Condition(t0, "f4", TransitionCondition.NotEqual, "df");
        m1.SetNextCondition(LogicConnector.AND, m2);
        m2.SetNextCondition(LogicConnector.AND, m3);
        m3.SetNextCondition(LogicConnector.AND, m4);

        GuardMapping lanesf1f2f3 = new GuardMapping();
        lanesf1f2f3.condition = m1;

        lanesf1f2f3.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d1"));
        lanesf1f2f3.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d2"));
        lanesf1f2f3.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d3"));
        lanesf1f2f3.Activations.add(new Activation(t0, "di2", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf1f2f3);

        // 6 6 2 6  (f1, f2, f4)

        Condition n1 = new Condition(t0, "f1", TransitionCondition.Equal, "df");
        Condition n2 = new Condition(t0, "f2", TransitionCondition.Equal, "df");
        Condition n3 = new Condition(t0, "f3", TransitionCondition.NotEqual, "df");
        Condition n4 = new Condition(t0, "f4", TransitionCondition.Equal, "df");
        n1.SetNextCondition(LogicConnector.AND, n2);
        n2.SetNextCondition(LogicConnector.AND, n3);
        n3.SetNextCondition(LogicConnector.AND, n4);

        GuardMapping lanesf1f2f4 = new GuardMapping();
        lanesf1f2f4.condition = n1;

        lanesf1f2f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d1"));
        lanesf1f2f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d2"));
        lanesf1f2f4.Activations.add(new Activation(t0, "di2", TransitionOperation.Move, "d3"));
        lanesf1f2f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf1f2f4);

        // 6 2 6 6  (f1, f3, f4)

        Condition o1 = new Condition(t0, "f1", TransitionCondition.Equal, "df");
        Condition o2 = new Condition(t0, "f2", TransitionCondition.NotEqual, "df");
        Condition o3 = new Condition(t0, "f3", TransitionCondition.Equal, "df");
        Condition o4 = new Condition(t0, "f4", TransitionCondition.Equal, "df");
        o1.SetNextCondition(LogicConnector.AND, o2);
        o2.SetNextCondition(LogicConnector.AND, o3);
        o3.SetNextCondition(LogicConnector.AND, o4);

        GuardMapping lanesf1f3f4 = new GuardMapping();
        lanesf1f3f4.condition = o1;

        lanesf1f3f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d1"));
        lanesf1f3f4.Activations.add(new Activation(t0, "di2", TransitionOperation.Move, "d2"));
        lanesf1f3f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d3"));
        lanesf1f3f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf1f3f4);

        // 2 6 6 6  (f2, f3, f4)

        Condition p1 = new Condition(t0, "f1", TransitionCondition.NotEqual, "df");
        Condition p2 = new Condition(t0, "f2", TransitionCondition.Equal, "df");
        Condition p3 = new Condition(t0, "f3", TransitionCondition.Equal, "df");
        Condition p4 = new Condition(t0, "f4", TransitionCondition.Equal, "df");
        p1.SetNextCondition(LogicConnector.AND, p2);
        p2.SetNextCondition(LogicConnector.AND, p3);
        p3.SetNextCondition(LogicConnector.AND, p4);

        GuardMapping lanesf2f3f4 = new GuardMapping();
        lanesf2f3f4.condition = p1;

        lanesf2f3f4.Activations.add(new Activation(t0, "di2", TransitionOperation.Move, "d1"));
        lanesf2f3f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d2"));
        lanesf2f3f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d3"));
        lanesf2f3f4.Activations.add(new Activation(t0, "di6", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(lanesf2f3f4);

        //  ALL LANES JAM

        // 5 5 5 5

        Condition q1 = new Condition(t0, "f1", TransitionCondition.Equal, "df");
        Condition q2 = new Condition(t0, "f2", TransitionCondition.Equal, "df");
        Condition q3 = new Condition(t0, "f3", TransitionCondition.Equal, "df");
        Condition q4 = new Condition(t0, "f4", TransitionCondition.Equal, "df");
        q1.SetNextCondition(LogicConnector.AND, q2);
        q2.SetNextCondition(LogicConnector.AND, q3);
        q3.SetNextCondition(LogicConnector.AND, q4);

        GuardMapping allJam = new GuardMapping();
        allJam.condition = q1;

        allJam.Activations.add(new Activation(t0, "di5", TransitionOperation.Move, "d1"));
        allJam.Activations.add(new Activation(t0, "di5", TransitionOperation.Move, "d2"));
        allJam.Activations.add(new Activation(t0, "di5", TransitionOperation.Move, "d3"));
        allJam.Activations.add(new Activation(t0, "di5", TransitionOperation.Move, "d4"));

        t0.GuardMappingList.add(allJam);

        t0.Delay = 0;
        pn.Transitions.add(t0);

        //t1

        PetriTransition t1 = new PetriTransition(pn);
        t1.SetName("T1");
        t1.InputPlaceName.add("d1");

        GuardMapping grd1 = new GuardMapping();
        grd1.condition = new Condition(t1,"d1",TransitionCondition.NotNull);

        grd1.Activations.add(new Activation(t1,"d1",TransitionOperation.SendOverNetwork,"op1"));

        t1.GuardMappingList.add(grd1);
        t1.Delay = 0;
        pn.Transitions.add(t1);

        //t2

        PetriTransition t2 = new PetriTransition(pn);
        t2.SetName("T2");
        t2.InputPlaceName.add("d2");

        GuardMapping grd2 = new GuardMapping();
        grd2.condition = new Condition(t2,"d2",TransitionCondition.NotNull);

        grd2.Activations.add(new Activation(t2,"d2",TransitionOperation.SendOverNetwork,"op2"));

        t2.GuardMappingList.add(grd2);
        t2.Delay = 0;
        pn.Transitions.add(t2);

        //t3

        PetriTransition t3 = new PetriTransition(pn);
        t3.SetName("T3");
        t3.InputPlaceName.add("d3");

        GuardMapping grd3 = new GuardMapping();
        grd3.condition = new Condition(t3,"d3",TransitionCondition.NotNull);

        grd3.Activations.add(new Activation(t3,"d3",TransitionOperation.SendOverNetwork,"op3"));

        t3.GuardMappingList.add(grd3);
        t3.Delay = 0;
        pn.Transitions.add(t3);

        //t4

        PetriTransition t4 = new PetriTransition(pn);
        t4.SetName("T4");
        t4.InputPlaceName.add("d4");

        GuardMapping grd4 = new GuardMapping();
        grd4.condition = new Condition(t4,"d4",TransitionCondition.NotNull);

        grd4.Activations.add(new Activation(t4,"d4",TransitionOperation.SendOverNetwork,"op4"));

        t4.GuardMappingList.add(grd4);
        t4.Delay = 0;
        pn.Transitions.add(t4);

        // frame

        pn.Delay = 2000;
        PetriNetWindow frame = new PetriNetWindow(false);
        frame.petriNet = pn;
        frame.setVisible(true);
    }
}