import java.util.Scanner;

public class StudentGrade30 {

    public static double calculateFinalGrade(double quiz, double midterm,
                                             double finalExam, double averageAssignment) {
        return 0.35 * quiz + 0.15 * midterm + 0.30 * finalExam + 0.20 * averageAssignment;
    }

    public static String determineStatus(double finalGrade) {
        if (finalGrade > 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalStudents = 0;
        int passCount = 0;
        int failCount = 0;
        String answer;

        do {
            System.out.print("Student name: ");
            String name = sc.nextLine();

            double quiz;
            do {
                System.out.print("  Quiz score: ");
                quiz = sc.nextDouble();
                if (quiz < 0 || quiz > 100) {
                    System.out.println("  Score must be 0-100. Try again!");
                }
            } while (quiz < 0 || quiz > 100);

            double midterm;
            do {
                System.out.print("  Midterm score: ");
                midterm = sc.nextDouble();
                if (midterm < 0 || midterm > 100) {
                    System.out.println("  Score must be 0-100. Try again!");
                }
            } while (midterm < 0 || midterm > 100);

            double finalExam;
            do {
                System.out.print("  Final Exam score: ");
                finalExam = sc.nextDouble();
                if (finalExam < 0 || finalExam > 100) {
                    System.out.println("  Score must be 0-100. Try again!");
                }
            } while (finalExam < 0 || finalExam > 100);

            double totalAssignment = 0;
            for (int i = 1; i <= 5; i++) {
                double assignment;
                do {
                    System.out.print("  Assignment " + i + " score: ");
                    assignment = sc.nextDouble();
                    if (assignment < 0 || assignment > 100) {
                        System.out.println("  Score must be 0-100. Try again!");
                    }
                } while (assignment < 0 || assignment > 100);
                totalAssignment += assignment;
            }
            double averageAssignment = totalAssignment / 5;

            double finalGrade = calculateFinalGrade(quiz, midterm, finalExam, averageAssignment);
            String status = determineStatus(finalGrade);

            System.out.printf("%s - Final Grade: %.2f, Status: %s%n", name, finalGrade, status);

            totalStudents++;
            if (status.equals("PASS")) {
                passCount++;
            } else {
                failCount++;
            }

            System.out.print("Add another student? (y/n): ");
            answer = sc.next();
            sc.nextLine();   // clear the new line before the next name
        } while (answer.equalsIgnoreCase("y"));

        System.out.println("Number of students: " + totalStudents);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + failCount);
        sc.close();
    }
}
