package task2_ocp;

public class ExpressShipping implements ShippingStrategy {
    @Override
    public double calculate(double weightKg) {
        return weightKg * 100.0 + 50.0;
    }
}
