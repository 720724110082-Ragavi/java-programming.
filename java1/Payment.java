
public class Payment {

    public static void main(String[] args) {

        final int transactionId1 = 101;
        final int transactionId2 = 102;
        final int transactionId3 = 103;

        String name = "Ragavi";

        double amount1 = 5000;
        double amount2 = 3000;
        double amount3 = 2000;

        System.out.println("Credit Card Payment");
        System.out.println("Customer Name: " + name);
        System.out.println("Transaction ID: " + transactionId1);
        System.out.println("Payment Amount: " + amount1);
        System.out.println("Payment Status: Successful");

        System.out.println();

        System.out.println("UPI Payment");
        System.out.println("Customer Name: " + name);
        System.out.println("Transaction ID: " + transactionId2);
        System.out.println("Payment Amount: " + amount2);
        System.out.println("Payment Status: Successful");

        System.out.println();

        System.out.println("Net Banking Payment");
        System.out.println("Customer Name: " + name);
        System.out.println("Transaction ID: " + transactionId3);
        System.out.println("Payment Amount: " + amount3);
        System.out.println("Payment Status: Successful");
    }
}

