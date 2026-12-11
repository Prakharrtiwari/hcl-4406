package task2_ocp;

public class StandardShipping implements ShippingStrategy {
    @Override
    public double calculate(double weightKg) {
        return weightKg * 50.0;
    }
}
