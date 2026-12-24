import java.util.Scanner;

public class Employee_30 {

    public static int findMaxHours(int[] employeeHours) {
        int max = employeeHours[0];
        for (int i = 1; i < employeeHours.length; i++) {
            if (employeeHours[i] > max) {
                max = employeeHours[i];
            }
        }
        return max;
    }

    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of employees: ");
        int numEmployees = sc.nextInt();
        sc.nextLine();   // clear the new line after the number

        String[] names = new String[numEmployees];
        int[][] hours = new int[numEmployees][5];

        // input
        for (int i = 0; i < numEmployees; i++) {
            System.out.print("Employee " + (i + 1) + " name: ");
            names[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("  Hours for day " + (j + 1) + ": ");
                    hours[i][j] = sc.nextInt();
                    if (hours[i][j] < 0 || hours[i][j] > 12) {
                        System.out.println("Invalid hours, please try again!");
                    }
                } while (hours[i][j] < 0 || hours[i][j] > 12);
            }
            sc.nextLine();   // clear the new line before the next name
        }

        // result for each employee
        int[] dayTotals = new int[5];

        System.out.println();
        for (int i = 0; i < numEmployees; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += hours[i][j];
                dayTotals[j] += hours[i][j];
            }

            int maxHours = findMaxHours(hours[i]);
            String status = determineOvertimeStatus(total);

            System.out.println(names[i] + " - total: " + total
                    + ", most hours in one day: " + maxHours
                    + ", status: " + status);
        }

        // result for each day
        System.out.println();
        System.out.println("Total hours of all employees for each day:");
        int highestDay = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Day " + (j + 1) + ": " + dayTotals[j]);
            if (dayTotals[j] > dayTotals[highestDay]) {
                highestDay = j;
            }
        }
        System.out.println("Day with the highest total: Day " + (highestDay + 1)
                + " (" + dayTotals[highestDay] + " hours)");
        sc.close();
    }
}
