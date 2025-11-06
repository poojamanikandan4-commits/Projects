import java.util.*;

public class CGPA_Calculator {

    private static final Map<String, Double> LETTER_MAP = createLetterMap();

    private static Map<String, Double> createLetterMap() {
        Map<String, Double> m = new HashMap<>();
        // A common 10-point mapping (modify to match your university if needed)
        m.put("A+", 10.0);
        m.put("A", 9.0);
        m.put("A-", 8.5);
        m.put("B+", 8.0);
        m.put("B", 7.0);
        m.put("B-", 6.5);
        m.put("C+", 6.0);
        m.put("C", 5.0);
        m.put("D", 4.0);
        m.put("F", 0.0);
        return m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== CGPA Calculator ===");
        System.out.println("You can enter grades either as numeric grade points (0.0 - 10.0) or letter grades (A+, A, A-, B+, ...).\n");

        int mode = chooseMode(sc);

        System.out.print("Enter number of semesters to calculate (enter 1 for a single semester): ");
        int semesters = readInt(sc, 1, Integer.MAX_VALUE);

        double totalWeightedPoints = 0.0;
        double totalCredits = 0.0;

        for (int sem = 1; sem <= semesters; sem++) {
            System.out.printf("\n--- Semester %d ---\n", sem);
            System.out.print("How many courses in semester " + sem + "? ");
            int courses = readInt(sc, 1, Integer.MAX_VALUE);

            double semWeightedPoints = 0.0;
            double semCredits = 0.0;

            for (int c = 1; c <= courses; c++) {
                System.out.printf("Course %d credits: ", c);
                double credits = readDouble(sc, 0.0, Double.MAX_VALUE);
                double gradePoint = 0.0;

                if (mode == 1) { // numeric input
                    System.out.printf("Course %d grade (numeric 0.0 - 10.0): ", c);
                    gradePoint = readDouble(sc, 0.0, 10.0);
                } else { // mode == 2 : letter or numeric allowed
                    System.out.printf("Course %d grade (letter like A+, A, B- OR numeric 0.0 - 10.0): ", c);
                    gradePoint = readGradeFlexible(sc);
                }

                semWeightedPoints += credits * gradePoint;
                semCredits += credits;
            }

            double semGPA = semCredits > 0 ? semWeightedPoints / semCredits : 0.0;
            System.out.printf("Semester %d GPA: %.3f (Total Credits: %.2f)\n", sem, semGPA, semCredits);

            totalWeightedPoints += semWeightedPoints;
            totalCredits += semCredits;
        }

        double cgpa = totalCredits > 0 ? totalWeightedPoints / totalCredits : 0.0;
        System.out.println("\n=== Results ===");
        System.out.printf("Total Credits: %.2f\n", totalCredits);
        System.out.printf("Cumulative CGPA: %.3f\n", cgpa);

        System.out.println("\nThanks for using CGPA Calculator. Modify LETTER_MAP in source if your university uses a different mapping.");
        sc.close();
    }

    private static int chooseMode(Scanner sc) {
        System.out.println("Choose input mode:");
        System.out.println("  1) Numeric grades only (enter grade points 0.0 - 10.0)");
        System.out.println("  2) Flexible: letter grades OR numeric grades");
        System.out.print("Enter choice (1 or 2): ");
        int choice = readInt(sc, 1, 2);
        return choice;
    }

    // Reads an integer within [min, max]
    private static int readInt(Scanner sc, int min, int max) {
        while (true) {
            try {
                String line = sc.nextLine().trim();
                int val = Integer.parseInt(line);
                if (val < min || val > max) throw new NumberFormatException();
                return val;
            } catch (Exception e) {
                System.out.print("Invalid integer. Please enter again: ");
            }
        }
    }

    // Reads a double within [min, max]
    private static double readDouble(Scanner sc, double min, double max) {
        while (true) {
            try {
                String line = sc.nextLine().trim();
                double val = Double.parseDouble(line);
                if (val < min || val > max) throw new NumberFormatException();
                return val;
            } catch (Exception e) {
                System.out.print("Invalid number. Please enter again: ");
            }
        }
    }

    // Flexible grade reader: accepts letter (A+, A, B-) or numeric 0-10
    private static double readGradeFlexible(Scanner sc) {
        while (true) {
            String token = sc.nextLine().trim().toUpperCase();
            // Try letter map first
            if (LETTER_MAP.containsKey(token)) {
                return LETTER_MAP.get(token);
            }
            // Try parsing numeric
            try {
                double val = Double.parseDouble(token);
                if (val < 0.0 || val > 10.0) throw new NumberFormatException();
                return val;
            } catch (Exception e) {
                System.out.print("Invalid grade. Enter letter (A+, A, B-) or numeric 0.0-10.0: ");
            }
        }
    }
}
