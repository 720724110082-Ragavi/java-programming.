
import java.util.Scanner;

class NumberPropertyAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                if (num > 0)
                    System.out.println("Positive");
                else if (num < 0)
                    System.out.println("Negative");
                else
                    System.out.println("Zero");
                break;

            case 2:
                System.out.println(num % 2 == 0 ? "Even" : "Odd");
                break;

            case 3:
                System.out.println(num % 5 == 0 ?
                    "Divisible by 5" : "Not divisible by 5");
                break;

            case 4:
                int original = num, reverse = 0;
                int temp = Math.abs(num);

                while (temp > 0) {
                    int rem = temp % 10;
                    reverse = reverse * 10 + rem;
                    temp /= 10;
                }

                if (num >= 0 && original == reverse)
                    System.out.println("Palindrome");
                else
                    System.out.println("Not Palindrome");
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}
