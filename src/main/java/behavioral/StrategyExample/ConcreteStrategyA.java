package behavioral.StrategyExample;

public class ConcreteStrategyA implements Strategy {
    @Override
    public void execute() {
        System.out.println("Executing Strategy A: Sorting data using QuickSort.");
    }
}