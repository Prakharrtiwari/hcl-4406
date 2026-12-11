package task4_dip;

public class UserService {
    private final Notifier notifier;

    public UserService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void register(String email) {
        System.out.println("Registered user: " + email);
        notifier.send(email, "Welcome to the platform!");
    }
}
