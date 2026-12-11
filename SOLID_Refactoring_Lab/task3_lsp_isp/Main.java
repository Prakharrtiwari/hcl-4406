package task3_lsp_isp;

public class Main {
    public static void main(String[] args) {
        // LSP check: both Birds can eat(), only Flyable birds fly()
        Bird sparrow = new Sparrow();
        Bird penguin = new Penguin();
        sparrow.eat();
        penguin.eat();
        ((Flyable) sparrow).fly();

        // ISP check: SimplePrinter only implements Printer, not Scanner
        Printer simple = new SimplePrinter();
        simple.print("Report.pdf");

        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.print("Invoice.pdf");
        mfp.scan("ID_Card.png");
    }
}
