import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String metFile = "src/main/resources/met_values.csv";
        String testFile = "src/main/resources/test_cases.csv";

        CaloriesBurnedCalculator calculator = new CaloriesBurnedCalculator();
        try {
            calculator.loadMetValues(metFile);

            try (BufferedReader br = new BufferedReader(new FileReader(testFile))) {
                String line;
                int lineNum = 0;
                while ((line = br.readLine()) != null) {
                    lineNum++;
                    if (lineNum == 1 && line.toLowerCase().contains("activity")) continue;

                    String[] fields = line.split(",");
                    if (fields.length < 5) {
                        System.out.println("Invalid data in line " + lineNum);
                        continue;
                    }

                    String activityType = fields[0].trim();
                    int hour = Integer.parseInt(fields[1].trim());
                    int minute = Integer.parseInt(fields[2].trim());
                    double weight = Double.parseDouble(fields[3].trim());
                    String unit = fields[4].trim();

                    try {
                        double calories = calculator.calculateCaloriesBurned(activityType, hour, minute, weight, unit);
                        System.out.println(activityType + " → " + calories + " kcal burned");
                    } catch (Exception e) {
                        System.out.println("Error in line " + lineNum + ": " + e.getMessage());
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error loading file: " + e.getMessage());
        }
    }
}