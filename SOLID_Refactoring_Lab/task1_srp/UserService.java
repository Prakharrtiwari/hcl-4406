package task1_srp;

public class UserService {
    private final UserValidator validator;
    private final UserRepository repository;
    private final EmailNotifier notifier;

    public UserService(UserValidator validator, UserRepository repository, EmailNotifier notifier) {
        this.validator = validator;
        this.repository = repository;
        this.notifier = notifier;
    }

    public void register(String email, String password) {
        validator.validate(email, password);
        repository.save(email);
        notifier.sendWelcomeEmail(email);
    }
}
