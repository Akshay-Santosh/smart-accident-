import java.util.Arrays;
import java.util.List;

/**
 * Main class that connects the small Java teaching examples.
 * Run this class to see objects, services, OOP and analytics working together.
 */
public class SmartAccidentDemo {

    public static void main(String[] args) {
        // 1. Create objects using the AccidentRecord constructor.
        AccidentRecord first = new AccidentRecord(
                1, "Bengaluru", "Highway", "Rainy", 8, 2, 82.0);
        AccidentRecord second = new AccidentRecord(
                2, "Mysuru", "City Road", "Clear", 17, 1, 48.0);
        AccidentRecord third = new AccidentRecord(
                3, "Bengaluru", "Highway", "Foggy", 21, 3, 76.0);

        // 2. Interface reference points to a concrete implementation object.
        AccidentRepository repository = new InMemoryAccidentRepository();

        // 3. Service uses the repository abstraction rather than depending
        //    directly on the concrete ArrayList implementation.
        AccidentService service = new AccidentService(repository);

        try {
            service.registerAccident(first);
            service.registerAccident(second);
            service.registerAccident(third);
        } catch (InvalidAccidentException exception) {
            System.out.println("Could not register record: " + exception.getMessage());
        }

        // 4. Classify a risk score using the project's category thresholds.
        System.out.println("Risk 82 => " + RiskClassifier.classify(82));

        // 5. Demonstrate inheritance and method overriding.
        List<User> users = Arrays.asList(
                new CitizenUser("Asha"),
                new OfficerUser("Ravi")
        );

        for (User user : users) {
            System.out.println(user.getName() + " — " + user.getRoleDescription());
        }

        // 6. Demonstrate polymorphism through an interface.
        NotificationChannel channel = new ConsoleNotification();
        channel.send("A road hazard report needs review.");

        // 7. Run summary calculations on the stored records.
        AccidentAnalyticsService analytics = new AccidentAnalyticsService();
        analytics.printSummary(repository.findAll());

        // 8. Show the request/response concept separately.
        ApiRequestResponseDemo.main(new String[0]);
    }
}
