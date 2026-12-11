package task4_dip;

public class EmailNotifier implements Notifier {
    @Override
    public void send(String to, String message) {
        System.out.println("Email sent to " + to + ": " + message);
    }
}
