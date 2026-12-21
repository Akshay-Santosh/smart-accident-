/**
 * Another User subclass. It overrides the same abstract method differently.
 */
public class OfficerUser extends User {
    public OfficerUser(String name) {
        super(name);
    }

    @Override
    public String getRoleDescription() {
        return "Government officer: can review and manage reports.";
    }
}
