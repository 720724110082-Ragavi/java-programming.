
import java.util.Scanner;

class DivisibilityChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        System.out.print("Enter divisor: ");
        int divisor = sc.nextInt();

        if (divisor != 0 && num % divisor == 0)
            System.out.println("Divisible");
        else if (divisor == 0)
            System.out.println("Cannot divide by zero");
        else
            System.out.println("Not Divisible");
    }
}

