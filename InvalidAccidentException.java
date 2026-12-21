/**
 * Custom checked exception for invalid accident input.
 * Extending Exception creates our own exception type.
 */
public class InvalidAccidentException extends Exception {
    public InvalidAccidentException(String message) {
        super(message);
    }
}
