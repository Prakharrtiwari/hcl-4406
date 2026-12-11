package task4_dip;

import java.util.ArrayList;
import java.util.List;

public class FakeNotifier implements Notifier {
    private final List<String> sentMessages = new ArrayList<>();

    @Override
    public void send(String to, String message) {
        sentMessages.add(to + " -> " + message);
    }

    public List<String> getSentMessages() {
        return sentMessages;
    }
}
