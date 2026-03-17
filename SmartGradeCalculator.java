import java.util.Scanner;

public class SmartGradeCalculator {

    // ANSI Color Codes
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String PURPLE = "\u001B[35m";

    public static String calculateGrade(double avg) {
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F";
    }

    public static String getRemark(String grade) {
        switch (grade) {
            case "A+": return "Outstanding Performance";
            case "A": return "Excellent Work";
            case "B": return "Very Good";
            case "C": return "Good Effort";
            case "D": return "Needs Improvement";
            default: return "Better Luck Next Time";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println(PURPLE + "====================================================" + RESET);
        System.out.println(CYAN + "         WELCOME TO ULTIMATE RESULT SYSTEM          " + RESET);
        System.out.println(PURPLE + "====================================================" + RESET);

        while (running) {

            System.out.print(YELLOW + "\nEnter Student Name (or type 'quit'): " + RESET);
            String studentName = sc.nextLine();

            if (studentName.equalsIgnoreCase("quit")) {
                System.out.println(RED + "Exiting System... Goodbye!" + RESET);
                break;
            }

            System.out.print(BLUE + "Enter Number of Subjects: " + RESET);
            int subjects = sc.nextInt();
            sc.nextLine();

            String[] subjectNames = new String[subjects];
            double[] marks = new double[subjects];

            double total = 0;
            boolean isFail = false;
            boolean restart = false;

            for (int i = 0; i < subjects; i++) {

                while (true) {
                    System.out.print(CYAN + "\nEnter Subject " + (i + 1) + " name (or type 'restart'): " + RESET);
                    String sub = sc.nextLine();

                    if (sub.equalsIgnoreCase("restart")) {
                        restart = true;
                        break;
                    }

                    // Check duplicate subject
                    boolean duplicate = false;
                    for (int j = 0; j < i; j++) {
                        if (subjectNames[j].equalsIgnoreCase(sub)) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println(RED + "Subject already exists! Enter a different subject." + RESET);
                    } else {
                        subjectNames[i] = sub;
                        break;
                    }
                }

                if (restart) break;

                while (true) {
                    System.out.print("Enter marks for " + subjectNames[i] + " (0-100) or -1 to restart: ");
                    marks[i] = sc.nextDouble();

                    if (marks[i] == -1) {
                        restart = true;
                        break;
                    }

                    if (marks[i] >= 0 && marks[i] <= 100) {
                        if (marks[i] < 35) isFail = true;
                        total += marks[i];
                        break;
                    } else {
                        System.out.println(RED + "Invalid Marks! Must be between 0-100." + RESET);
                    }
                }

                sc.nextLine();
                if (restart) break;
            }

            if (restart) {
                System.out.println(YELLOW + "\nRestarting Entry...\n" + RESET);
                continue;
            }

            double average = total / subjects;
            String grade = calculateGrade(average);
            String remark = getRemark(grade);

            double highest = marks[0];
            double lowest = marks[0];
            String highestSub = subjectNames[0];
            String lowestSub = subjectNames[0];

            for (int i = 1; i < subjects; i++) {
                if (marks[i] > highest) {
                    highest = marks[i];
                    highestSub = subjectNames[i];
                }
                if (marks[i] < lowest) {
                    lowest = marks[i];
                    lowestSub = subjectNames[i];
                }
            }

            System.out.println(PURPLE + "\n====================================================" + RESET);
            System.out.println(GREEN + "                    RESULT CARD                     " + RESET);
            System.out.println(PURPLE + "====================================================" + RESET);

            System.out.println("Student Name : " + studentName);
            System.out.println("----------------------------------------------------");

            for (int i = 0; i < subjects; i++) {
                System.out.println(subjectNames[i] + " : " + marks[i]);
            }

            System.out.println("----------------------------------------------------");
            System.out.printf("Total Marks        : %.2f / %.2f\n", total, subjects * 100.0);
            System.out.printf("Average Percentage : %.2f%%\n", average);

            if (grade.equals("F")) {
                System.out.println("Grade              : " + RED + grade + RESET);
            } else {
                System.out.println("Grade              : " + GREEN + grade + RESET);
            }

            System.out.println("Remark             : " + remark);
            System.out.println("Highest Subject    : " + highestSub + " (" + highest + ")");
            System.out.println("Lowest Subject     : " + lowestSub + " (" + lowest + ")");
            System.out.println("Overall Status     : " + (isFail ? RED + "FAIL" : GREEN + "PASS") + RESET);

            System.out.println(PURPLE + "====================================================" + RESET);

            System.out.print(YELLOW + "\n1. Restart\n2. Quit\nEnter choice: " + RESET);
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 2) {
                running = false;
                System.out.println(GREEN + "\nThank you for using Smart Grade Calculator!" + RESET);
            }
        }

        sc.close();
    }
}