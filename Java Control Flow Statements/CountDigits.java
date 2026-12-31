
import java.util.Scanner;

class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int count = 0;
        long temp = Math.abs((long) num);

        if (temp == 0) count = 1;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        System.out.println("Total digits = " + count);
    }
}

