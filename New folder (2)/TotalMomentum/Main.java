import java.util.Scanner;

class Main {

    static class Node {
        int mass, velocity;
        Node next;

        Node(int m, int v) {
            mass = m;
            velocity = v;
            next = null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {

            int m = sc.nextInt();
            int v = sc.nextInt();

            Node newNode = new Node(m, v);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        long total = 0;

        Node temp = head;

        while (temp != null) {

            total = total + (long) temp.mass * temp.velocity;

            temp = temp.next;
        }

        System.out.println(total);

        sc.close();
    }
}