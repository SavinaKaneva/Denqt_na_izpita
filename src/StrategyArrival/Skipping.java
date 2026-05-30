package StrategyArrival;

public class Skipping implements ArrivalStrategy{
    @Override
    public void arrive() {
        System.out.println("Skipped to uni.");
    }
}
