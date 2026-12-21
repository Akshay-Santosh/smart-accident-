/**
 * Service class: contains application rules and coordinates other objects.
 */
public class AccidentService {
    private final AccidentRepository repository;

    // Constructor injection: repository implementation is supplied from outside.
    public AccidentService(AccidentRepository repository) {
        this.repository = repository;
    }

    public void registerAccident(AccidentRecord accident)
            throws InvalidAccidentException {
        // Basic validation before saving the object.
        if (accident == null) {
            throw new InvalidAccidentException("Accident record cannot be null.");
        }
        if (accident.getRiskScore() < 0 || accident.getRiskScore() > 100) {
            throw new InvalidAccidentException("Risk score must be 0 to 100.");
        }
        repository.add(accident);
    }

    public AccidentRecord getAccident(int id) {
        return repository.findById(id);
    }
}
