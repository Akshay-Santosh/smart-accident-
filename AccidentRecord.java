/**
 * Represents one accident record.
 *
 * OOP concepts:
 * 1. Class: AccidentRecord is a blueprint for accident objects.
 * 2. Fields: store the state/data of one accident.
 * 3. Encapsulation: fields are private; outside code uses getters.
 * 4. Constructor: initialises an object when 'new AccidentRecord(...)' is used.
 */
public class AccidentRecord {
    private final int id;
    private final String city;
    private final String roadType;
    private final String weather;
    private final int hour;
    private final int casualties;
    private final double riskScore;

    // Constructor: receives values and assigns them to this object's fields.
    public AccidentRecord(int id, String city, String roadType, String weather,
                          int hour, int casualties, double riskScore) {
        this.id = id;
        this.city = city;
        this.roadType = roadType;
        this.weather = weather;
        this.hour = hour;
        this.casualties = casualties;
        this.riskScore = riskScore;
    }

    // Getters provide controlled read access to private fields.
    public int getId() { return id; }
    public String getCity() { return city; }
    public String getRoadType() { return roadType; }
    public String getWeather() { return weather; }
    public int getHour() { return hour; }
    public int getCasualties() { return casualties; }
    public double getRiskScore() { return riskScore; }

    // A method that returns a readable description of this object.
    @Override
    public String toString() {
        return "AccidentRecord{id=" + id + ", city='" + city
                + "', riskScore=" + riskScore + "}";
    }
}
