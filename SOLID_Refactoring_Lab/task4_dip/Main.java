package task4_dip;

public class Main {
    public static void main(String[] args) {
        // 1. Test with FakeNotifier (no real email sent)
        FakeNotifier fake = new FakeNotifier();
        UserService testService = new UserService(fake);
        testService.register("test@example.com");

        if (fake.getSentMessages().size() != 1) {
            throw new AssertionError("Expected 1 notification");
        }
        System.out.println("Test passed! Captured: " + fake.getSentMessages().get(0));

        // 2. Run with real EmailNotifier
        UserService prodService = new UserService(new EmailNotifier());
        prodService.register("rahul@example.com");
    }
}
