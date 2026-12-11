package task3_lsp_isp;

public class MultiFunctionPrinter implements Printer, Scanner {
    @Override
    public void print(String doc) {
        System.out.println("MultiFunctionPrinter printing: " + doc);
    }

    @Override
    public void scan(String doc) {
        System.out.println("MultiFunctionPrinter scanning: " + doc);
    }
}
