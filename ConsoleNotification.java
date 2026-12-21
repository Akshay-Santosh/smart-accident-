/**
 * One implementation of NotificationChannel.
 * The same send() method name can have different implementations
 * in other classes (for example, email or SMS adapters).
 */
public class ConsoleNotification implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("[DEMO NOTIFICATION] " + message);
    }
}
