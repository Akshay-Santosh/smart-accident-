import java.util.List;

/**
 * Interface = a contract describing operations without specifying their
 * implementation. This is an example of abstraction.
 */
public interface AccidentRepository {
    void add(AccidentRecord accident);
    List<AccidentRecord> findAll();
    AccidentRecord findById(int id);
}
