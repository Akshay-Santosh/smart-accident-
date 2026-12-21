/**
 * Converts a numeric risk score into a risk category.
 *
 * This mirrors the category thresholds in backend/risk_intelligence.py:
 * Critical >= 75, High >= 55, Moderate >= 30, otherwise Low.
 */
public class RiskClassifier {

    // static means this method belongs to the class; no object is required.
    public static RiskLevel classify(double score) {
        // Validate the input before applying the category conditions.
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Risk score must be between 0 and 100");
        }

        // Conditions are checked from the highest threshold downwards.
        if (score >= 75.0) {
            return RiskLevel.CRITICAL;
        } else if (score >= 55.0) {
            return RiskLevel.HIGH;
        } else if (score >= 30.0) {
            return RiskLevel.MODERATE;
        } else {
            return RiskLevel.LOW;
        }
    }
}
