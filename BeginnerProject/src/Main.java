import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator ===");
        System.out.println("Enter a mark from 0 to 100:");

        int mark = input.nextInt();
        input.close();

        if (mark < 0 || mark > 100) {
            System.out.println("Invalid mark. Please enter a number from 0 to 100.");
            return;
        }

        String grade = calculateGrade(mark);
        System.out.println("Mark: " + mark);
        System.out.println("Grade: " + grade);
    }

    public static String calculateGrade(int mark) {
        if (mark >= 90) {
            return "A";
        } else if (mark >= 80) {
            return "B";
        } else if (mark >= 70) {
            return "C";
        } else if (mark >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}
