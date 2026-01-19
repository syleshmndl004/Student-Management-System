// Simple GradeCalculator with a method to compute average grade
public class GradeCalculator {

    // Calculate average from an array of double grades
    // Returns 0 if array is empty or null to avoid division by zero
    public static double calculateAverage(double[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }

    // Overload: calculate average for integer grades
    public static double calculateAverage(int[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }
}
