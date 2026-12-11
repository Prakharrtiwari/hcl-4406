package task1_srp;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService(
                new UserValidator(),
                new UserRepository(),
                new EmailNotifier()
        );
        userService.register("rahul@example.com", "secret123");
    }
}
