package task3_lsp_isp;

public class SimplePrinter implements Printer {
    @Override
    public void print(String doc) {
        System.out.println("SimplePrinter printing: " + doc);
    }
}
