/**
 * Abstract parent class for different kinds of users.
 * It cannot be instantiated directly; subclasses provide a concrete role.
 */
public abstract class User {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Abstract method: each child class must provide its own implementation.
    public abstract String getRoleDescription();
}
