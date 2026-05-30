package StrategyArrival;

public class Teleportation implements ArrivalStrategy{
    @Override
    public void arrive() {
        System.out.println("Teleported to uni.");
    }
}
