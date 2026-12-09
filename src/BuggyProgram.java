
public class BuggyProgram {

    // Method 1: Get a grade based on the score
    public static String getGrade(int score) {
        if (score >= 90) {
            return "Exceeds";
        } else if (score >= 80) {
            return "Meets";
        } else {
            return "Does Not Meet";
        }
    }

    // Method 2: Add all even numbers in an array
    public static int sumEvenNumbers(int[] values) {
        int sum = 0;

        for (int i = 0; i < values.length; i++) {
            if (values[i] % 2 == 0) {
                sum += values[i];
            }
        }

        return sum;
    }

    // Method 3: Add numbers between start and end
    public static int sumRange(int start, int end) {
        int sum = 0;

        if (start <= end) {
            for (int i = start; i <= end; i++) {
                sum += i;
            }
        } else {
            for (int i = start; i >= end; i--) {
                sum += i;
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Test the program using the JUnit tests");
    }
}
