package edu.haramaya.cosc3053.day02;
import java.util.Scanner;
public class GradeCalc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== STUDENT GRADE CALCULATOR ===");
        double mark = -1.0;
        do {
            System.out.print("Enter exam mark [0.0 - 100.0]: ");
            mark = scanner.nextDouble();
        
            if (mark < 0.0 || mark > 100.0) {
                System.out.println("Invalid Score! Mark must be between 0.0 and 100.0.");
            }
        
        } while (mark < 0.0 || mark > 100.0);
        char grade;

        if (mark >= 90) {
            grade = 'A';
        } else if (mark >= 80) {
            grade = 'B';
        } else if (mark >= 70) {
            grade = 'C';
        } else if (mark >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        String remark = switch (grade) {
            case 'A' -> "Excellent!";
            case 'B' -> "Very Good!";
            case 'C' -> "Good!";
            case 'D' -> "You Passed.";
            default -> "You Failed. Keep Practicing!";
        };
        System.out.println("\n===== RESULT =====");
        System.out.println("Exam Mark : " + mark);
        System.out.println("Grade     : " + grade);
        System.out.println("Remark    : " + remark);
        scanner.close();
    }
    
}
