import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] count = new int[101];

        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }

        int pairs = 0;

        for (int i = 1; i <= 100; i++) {
            pairs = pairs + count[i] / 2;
        }

        System.out.println(pairs);

        sc.close();
    }
}