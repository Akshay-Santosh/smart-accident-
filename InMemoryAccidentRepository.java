import java.util.ArrayList;
import java.util.List;

/**
 * A simple in-memory implementation of AccidentRepository.
 *
 * ArrayList stores a resizable sequence of AccidentRecord objects.
 * This is only a teaching implementation; the real project persists data
 * in SQLite through its Python database modules.
 */
public class InMemoryAccidentRepository implements AccidentRepository {
    private final List<AccidentRecord> records = new ArrayList<>();

    @Override
    public void add(AccidentRecord accident) {
        records.add(accident);
    }

    @Override
    public List<AccidentRecord> findAll() {
        // Return a copy so callers cannot directly change our internal list.
        return new ArrayList<>(records);
    }

    @Override
    public AccidentRecord findById(int id) {
        // Enhanced for loop: visit each record in the list.
        for (AccidentRecord record : records) {
            if (record.getId() == id) {
                return record;
            }
        }
        return null; // null means no matching record was found.
    }
}
