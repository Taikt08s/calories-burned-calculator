import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CaloriesBurnedCalculator {
    private final Map<String, Double> metValues = new HashMap<>();

    public void loadMetValues(String filePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNum = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                if (lineNum == 1 && line.toLowerCase().contains("activity")) continue;
                String[] parts = line.split(",");
                if (parts.length < 2) continue;
                String activityType = parts[0].trim();
                double met = Double.parseDouble(parts[1].trim());
                metValues.put(activityType, met);
            }
        }
    }

    public double calculateCaloriesBurned(String activityType, int durationHour, int durationMinute,
                                          double bodyWeight, String weightUnit) {
        if (!metValues.containsKey(activityType)) {
            throw new IllegalArgumentException("Invalid activity type: " + activityType);
        }
        if (bodyWeight <= 0) {
            throw new IllegalArgumentException("Body weight must be greater than 0.");
        }
        if (durationHour < 0 || durationMinute < 0 || (durationHour == 0 && durationMinute == 0)) {
            throw new IllegalArgumentException("Duration must be greater than 0.");
        }

        double met = metValues.get(activityType);
        int totalMinutes = durationHour * 60 + durationMinute;

        double weightInKg = weightUnit.equalsIgnoreCase("lbs")
                ? bodyWeight * 0.453592
                : bodyWeight;

        double calories = met * weightInKg * totalMinutes / 60.0;
        return Math.round(calories);
    }
}
