import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Demonstrates Java JDBC structure for connecting to SQLite and reading data.
 *
 * Compile: javac *.java
 * Runtime note: to run this class, add an SQLite JDBC driver JAR to the classpath
 * and provide a suitable database file/table. The working project uses Python's
 * SQLite integration; this is a Java concept example.
 */
public class SqliteJdbcExample {

    public static void showAccidentCount(String databaseUrl) {
        String sql = "SELECT COUNT(*) AS total FROM synthetic_accidents";

        // try-with-resources automatically closes connection and statement.
        try (Connection connection = DriverManager.getConnection(databaseUrl);
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                int total = result.getInt("total");
                System.out.println("Accident records: " + total);
            }

        } catch (SQLException exception) {
            // Handle database errors instead of crashing without explanation.
            System.out.println("Database operation failed: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        // Example URL. A real run needs the SQLite JDBC driver on the classpath.
        showAccidentCount("jdbc:sqlite:data/accidents_50k.sqlite3");
    }
}
