package task3_lsp_isp;

public class Sparrow implements Bird, Flyable {
    @Override
    public void eat() {
        System.out.println("Sparrow is eating seeds");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}
