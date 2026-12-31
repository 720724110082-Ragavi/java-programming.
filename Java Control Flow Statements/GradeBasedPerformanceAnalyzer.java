
import java.util.Scanner;

class GradeBasedPerformanceAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grade (A/B/C/D/F): ");
        char grade = Character.toUpperCase(sc.next().charAt(0));

        switch (grade) {
            case 'A':
                System.out.println("Excellent - Outstanding");
                break;
            case 'B':
                System.out.println("Very Good - Keep it up");
                break;
            case 'C':
                System.out.println("Good - Improve more");
                break;
            case 'D':
                System.out.println("Average - Need practice");
                break;
            case 'F':
                System.out.println("Fail - Work harder");
                break;
            default:
                System.out.println("Invalid grade");
        }
    }
}
