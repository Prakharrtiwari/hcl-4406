package task2_ocp;

public class ShippingCalculator {
    public double calculateCost(ShippingStrategy strategy, double weightKg) {
        return strategy.calculate(weightKg);
    }
}
