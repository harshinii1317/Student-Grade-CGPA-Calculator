
import java.util.Scanner;

public class GradeCalculator {

    public static int readValidMark(Scanner sc, String subject) {
        int mark;

        while (true) {
            System.out.print("Enter " + subject + " mark (0-100): ");

            try {
                mark = Integer.parseInt(sc.nextLine());

                if (mark >= 0 && mark <= 100) {
                    return mark;
                } else {
                    System.out.println("Invalid mark! Enter between 0 and 100.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    public static double calculateAverage(int[] marks) {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return (double) total / marks.length;
    }

    public static String assignGrade(double percentage) {
        if (percentage >= 90)
            return "A+";
        else if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 50)
            return "D";
        else
            return "F";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE CALCULATOR =====");

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        int subjects;

        while (true) {
            System.out.print("Enter number of subjects: ");

            try {
                subjects = Integer.parseInt(sc.nextLine());

                if (subjects > 0) {
                    break;
                }

                System.out.println("Enter at least one subject!");

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
            }
        }

        int[] marks = new int[subjects];
        int highest = 0;
        int total = 0;

        for (int i = 0; i < subjects; i++) {
            marks[i] = readValidMark(sc, "Subject " + (i + 1));

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
            }
        }

        double percentage = calculateAverage(marks);
        String grade = assignGrade(percentage);

        System.out.println("\n================================");
        System.out.println("          REPORT CARD");
        System.out.println("================================");
        System.out.println("Student Name : " + name);
        System.out.println("Total Marks  : " + total);
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("Highest Mark : " + highest);
        System.out.println("Grade        : " + grade);
        System.out.println("================================");

        sc.close();
    }
}
