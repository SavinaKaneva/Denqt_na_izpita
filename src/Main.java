import DecoratorPowers.*;
import SingletonUni.University;
import StrategyArrival.BusNap;
import StrategyArrival.Skipping;
import StrategyArrival.Teleportation;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Denqt na kontrolnoto");


        University university=University.getInstance();

        List<Student>students=new ArrayList<>();
        students.add(new FastWriting(new PowerlessStudent("Savinka","wonderkid",new Teleportation())));
        students.add(new Telepathy(new PowerlessStudent("Niki","fitness maniac",new Skipping())));
        students.add(new SuperConcentration(new PowerlessStudent("Masha","kalitko",new BusNap())));

        university.sitExam(students);



    }
}