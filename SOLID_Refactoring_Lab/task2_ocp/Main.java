package task2_ocp;

public class Main {
    public static void main(String[] args) {
        ShippingCalculator calculator = new ShippingCalculator();
        System.out.println("Standard (3kg): ₹" + calculator.calculateCost(new StandardShipping(), 3));
        System.out.println("Express (3kg): ₹" + calculator.calculateCost(new ExpressShipping(), 3));
    }
}
