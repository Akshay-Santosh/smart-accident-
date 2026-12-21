import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Demonstrates summary analytics using Java collections and loops.
 * Related working-project module: backend/analysis.py.
 */
public class AccidentAnalyticsService {

    public void printSummary(List<AccidentRecord> records) {
        int total = records.size();

        // Guard condition prevents division by zero and invalid summary output.
        if (total == 0) {
            System.out.println("No accident records available.");
            return;
        }

        int casualtyTotal = 0;
        double riskTotal = 0.0;
        int highRiskCount = 0;

        // HashMap stores each city and its number of records.
        Map<String, Integer> cityCounts = new HashMap<>();

        for (AccidentRecord record : records) {
            casualtyTotal += record.getCasualties();
            riskTotal += record.getRiskScore();

            if (record.getRiskScore() >= 55.0) {
                highRiskCount++;
            }

            String city = record.getCity();
            // getOrDefault returns 0 if the city is not yet in the map.
            cityCounts.put(city, cityCounts.getOrDefault(city, 0) + 1);
        }

        double averageRisk = riskTotal / total;
        double highRiskPercent = (highRiskCount * 100.0) / total;

        System.out.println("--- Accident summary (Java example) ---");
        System.out.println("Total records: " + total);
        System.out.println("Total casualties: " + casualtyTotal);
        System.out.printf("Average risk score: %.2f%n", averageRisk);
        System.out.printf("High-risk records (>=55): %d (%.1f%%)%n",
                highRiskCount, highRiskPercent);
        System.out.println("Records grouped by city: " + cityCounts);
    }
}
