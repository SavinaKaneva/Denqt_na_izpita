package StrategyArrival;

public class BusNap implements ArrivalStrategy{
    @Override
    public void arrive() {
        System.out.println("Took a nap on the bus to uni.");
    }
}
