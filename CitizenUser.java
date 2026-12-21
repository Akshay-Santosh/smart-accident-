/**
 * CitizenUser inherits common user data and behaviour from User.
 * 'extends' is the Java keyword used for class inheritance.
 */
public class CitizenUser extends User {
    public CitizenUser(String name) {
        super(name); // Calls the parent class constructor.
    }

    @Override
    public String getRoleDescription() {
        return "Citizen: can submit a road or accident report.";
    }
}
