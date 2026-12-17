public class Gradebook {
    public static void main(String[] args) {
        // Student names (rows)
        String[] students = {"Alice", "Bob", "Charlie", "Diana"};

        // Assignment names (columns)
        String[] assignments = {"Quiz 1", "Midterm", "Project", "Final"};

        // 2D Array: rows = students, columns = assignments
        double[][] grades = {
                {88.5, 92.0, 95.0, 90.0}, // Alice
                {76.0, 81.5, 84.0, 79.5}, // Bob
                {95.0, 98.0, 91.5, 94.0}, // Charlie
                {68.0, 74.5, 80.0, 82.0}  // Diana
        };

        // 1. Display the Gradebook Table & Student Averages
        System.out.println("=== CLASS GRADEBOOK ===");
        System.out.printf("%-10s", "Student");
        for (String assignment : assignments) {
            System.out.printf("%-10s", assignment);
        }
        System.out.println("Average");
        System.out.println("------------------------------------------------------------");

        for (int row = 0; row < grades.length; row++) {
            System.out.printf("%-10s", students[row]);
            double rowSum = 0;

            for (int col = 0; col < grades[row].length; col++) {
                System.out.printf("%-10.1f", grades[row][col]);
                rowSum += grades[row][col];
            }

            double studentAverage = rowSum / grades[row].length;
            System.out.printf("%.2f%%%n", studentAverage);
        }

        // 2. Calculate and Display Assignment Averages (by column)
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-10s", "Avg:");
        for (int col = 0; col < assignments.length; col++) {
            double colSum = 0;
            for (int row = 0; row < grades.length; row++) {
                colSum += grades[row][col];
            }
            double assignmentAverage = colSum / grades.length;
            System.out.printf("%-10.1f", assignmentAverage);
        }
        System.out.println();
    }
}