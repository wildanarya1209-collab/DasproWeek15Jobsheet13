# PRACTICE JOBSHEET - SESSION 15: 1D ARRAYS, 2D ARRAYS, AND FUNCTIONS

## Student Identity

- Name: Wildan Arya Indradiansyah
- Student ID (NIM): 264107020257
- Class / No. Attendance : TI-1I / 30

---

# 1. Objectives

The objectives of this practicum are:

1. Students can review the concepts of one-dimensional arrays, two-dimensional arrays, and functions in Java.
2. Students can choose the right array structure (1D or 2D) based on the needs of a case study.
3. Students can separate program logic into functions that are called from main.

---

# 2. Assignments

Time: 200 minutes

## 2.1 Assignment 1: Internet Speed Evaluation for One Customer

An internet service provider tests the connection speed of one customer 5 times in a row, in Mbps. A value of 0 means the connection dropped, so that test failed. The program reads the five results, stores them in a one-dimensional array of size 5, and counts the failed tests. Then it calculates the average speed of the successful tests only and shows the status ACCEPTABLE if the average is at least 20, otherwise NOT ACCEPTABLE.

### 2.1.1 Java Program Code

The file is Internet30.java. The input part and the function calculateAverage come from the job sheet. The function determineStatus was written by me.

```java
import java.util.Scanner;

public class Internet30 {

    public static double calculateAverage(double[] testResults, int failedCount) {
        double total = 0;
        int successCount = testResults.length - failedCount;

        for (double value : testResults) {
            total += value;
        }

        if (successCount == 0) {
            return 0;
        }
        return total / successCount;
    }

    public static String determineStatus(double average) {
        if (average >= 20) {
            return "ACCEPTABLE";
        } else {
            return "NOT ACCEPTABLE";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] testResults = new double[5];
        int failedCount = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
            testResults[i] = sc.nextDouble();
            if (testResults[i] == 0) {
                failedCount++;
            }
        }

        double average = calculateAverage(testResults, failedCount);
        String status = determineStatus(average);

        System.out.println("Failed tests: " + failedCount);
        System.out.println("Average speed: " + average);
        System.out.println("Status: " + status);
        sc.close();
    }
}
```

The array testResults keeps the five speeds, and the variable failedCount goes up by 1 every time a value is 0. The function calculateAverage adds all the values with an enhanced for loop. The failed tests are 0, so they do not change the total. The number of successful tests is the array length minus failedCount, and the total is divided by that number. If all the tests failed, successCount is 0, so the function returns 0 and the program does not divide by zero. The function determineStatus takes the average and returns a String. Both functions are called from main, and main prints the results.

### 2.1.2 Running Results / Output Screenshot

> Insert the screenshot of the program output here. (To be completed - the program has not been run yet.)

Expected output for the example in the job sheet (values 25, 0, 30, 20, 0). The job sheet says failed tests = 2, average = 25.0, and status = ACCEPTABLE. This is an example only, not yet confirmed by running the program:

```text
Test #1 (Mbps): 25
Test #2 (Mbps): 0
Test #3 (Mbps): 30
Test #4 (Mbps): 20
Test #5 (Mbps): 0
Failed tests: 2
Average speed: 25.0
Status: ACCEPTABLE
```

Expected output when all the tests fail (example only, calculated from the code):

```text
Test #1 (Mbps): 0
Test #2 (Mbps): 0
Test #3 (Mbps): 0
Test #4 (Mbps): 0
Test #5 (Mbps): 0
Failed tests: 5
Average speed: 0.0
Status: NOT ACCEPTABLE
```

---

## 2.2 Assignment 2: Work Hours Summary for Several Employees

The HR department wants to summarize the working hours of several employees over 5 working days. The number of employees is entered first. For each employee, the program reads the name and the working hours of day 1 to day 5. The hours must be from 0 to 12. If the input is invalid, the program shows "Invalid hours, please try again!" and asks for the same day again. For each employee, the program shows the most hours worked in one day and the status OVERTIME if the total is more than 40, otherwise NO OVERTIME. At the end, it shows the total hours of all employees for each day and the day with the highest total.

### 2.2.1 Java Program Code

The file is Employee_30.java. The job sheet does not give the code for this assignment, so the code was written from the requirements.

```java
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
```

A two-dimensional array fits this case, because every employee (a row) has the same 5 days (the columns). So hours[i][j] is the hours of employee i on day j. The names are text, so they are kept in a separate array names, and the same index i links a name to its row.

The do-while loop asks for the hours again as long as the value is not from 0 to 12. The two sc.nextLine() lines after nextInt are needed because nextInt does not read the end of the line, and the next nextLine would read an empty text for the name.

In the second part, a loop over the employees adds the hours of one employee into total. At the same time, it adds each day into the array dayTotals, so the column totals are ready without another loop. The function findMaxHours gets one row (hours[i]) and returns the biggest value. The function determineOvertimeStatus gets the total and returns OVERTIME when the total is more than 40, so exactly 40 hours is NO OVERTIME. Both functions are called from main for each employee. For the highest day, the check dayTotals[j] > dayTotals[highestDay] uses >, so when two days have the same total, the earlier day is shown.

### 2.2.2 Running Results / Output Screenshot

> Insert the screenshot of the program output here. (To be completed - the program has not been run yet.)

Expected output for the example in the job sheet (Sari: 8, 9, 10, 8, 9 and Joko: 7, 8, 8, 6, 8). The job sheet says Sari has total 44, max 10, OVERTIME, Joko has total 37, max 8, NO OVERTIME, the day totals are 15, 17, 18, 14, 17, and the highest day is day 3. This is an example only, and the wording of the lines comes from my code. It is not yet confirmed by running the program:

```text
Enter the number of employees: 2
Employee 1 name: Sari
  Hours for day 1: 8
  Hours for day 2: 9
  Hours for day 3: 10
  Hours for day 4: 8
  Hours for day 5: 9
Employee 2 name: Joko
  Hours for day 1: 7
  Hours for day 2: 8
  Hours for day 3: 8
  Hours for day 4: 6
  Hours for day 5: 8

Sari - total: 44, most hours in one day: 10, status: OVERTIME
Joko - total: 37, most hours in one day: 8, status: NO OVERTIME

Total hours of all employees for each day:
Day 1: 15
Day 2: 17
Day 3: 18
Day 4: 14
Day 5: 17
Day with the highest total: Day 3 (18 hours)
```

Expected output when an invalid value is entered (example only, calculated from the code). The program asks for the same day again:

```text
  Hours for day 2: 15
Invalid hours, please try again!
  Hours for day 2: 9
```

---

## 2.3 Assignment 3: Student Grade Summary Using Functions

A lecturer wants to summarize the final grades of the students in one class. The number of students is not fixed, so after each student the program asks "Add another student? (y/n):". For each student, the program reads the name, the Quiz, Midterm, and Final Exam scores, and 5 Assignment scores. Every score must be from 0 to 100, and the program asks again if it is invalid. The Final Grade (FG) is 35% Quiz + 15% Midterm + 30% Final Exam + 20% average Assignment. The status is PASS if FG is more than 50, otherwise FAIL. At the end, the program shows the number of students, the number who passed, and the number who failed.

### 2.3.1 Java Program Code

The file is StudentGrade30.java. The job sheet does not give the code for this assignment, so the code was written from the requirements.

```java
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
```

This program does not need an array, because it only keeps the counters totalStudents, passCount, and failCount. The outer do-while loop runs once for each student, so at least one student is always entered. It continues only when the answer is y or Y. Any other answer ends the loop. The inner do-while loops ask for a score again when it is outside 0 to 100. The five assignment scores are read with a for loop, added into totalAssignment, and divided by 5 to get averageAssignment.

The function calculateFinalGrade takes the four scores and returns FG with the weights from the job sheet. The function determineStatus takes FG and returns PASS or FAIL. Because the job sheet says FG must be more than 50, an FG of exactly 50 is FAIL. Both functions are called from main for every student. The line sc.nextLine() after sc.next() is needed so the next name is not read as an empty text.

### 2.3.2 Running Results / Output Screenshot

> Insert the screenshot of the program output here. (To be completed - the program has not been run yet.)

Expected output for two students (example only, with values chosen by me and calculated from the code; not yet confirmed by running the program). For the first student, the average Assignment is (80 + 90 + 70 + 100 + 60) / 5 = 80, so FG = 28 + 10.5 + 27 + 16 = 81.5. For the second student, the average Assignment is 50, so FG = 14 + 7.5 + 9 + 10 = 40.5. The score 105 is entered once to show the retry message:

```text
Student name: Ani
  Quiz score: 80
  Midterm score: 70
  Final Exam score: 90
  Assignment 1 score: 80
  Assignment 2 score: 90
  Assignment 3 score: 70
  Assignment 4 score: 100
  Assignment 5 score: 60
Ani - Final Grade: 81.50, Status: PASS
Add another student? (y/n): y
Student name: Budi
  Quiz score: 40
  Midterm score: 50
  Final Exam score: 105
  Score must be 0-100. Try again!
  Final Exam score: 30
  Assignment 1 score: 50
  Assignment 2 score: 50
  Assignment 3 score: 50
  Assignment 4 score: 50
  Assignment 5 score: 50
Budi - Final Grade: 40.50, Status: FAIL
Add another student? (y/n): n
Number of students: 2
Passed: 1
Failed: 1
```