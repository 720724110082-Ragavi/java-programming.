
public class Account {

    public static void main(String[] args) {

        final int accountNumber = 101;
        final double minimumBalance = 1000;

        String name = "Ragavi";
        double balance = 5000;
        double deposit = 2000;
        double withdraw = 1500;

        System.out.println("Savings Account Details");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + name);

        balance = balance + deposit;
        System.out.println("After Deposit: " + balance);

        if (balance - withdraw >= minimumBalance) {
            balance = balance - withdraw;
            System.out.println("After Withdrawal: " + balance);
        } else {
            System.out.println("Minimum Balance Required");
        }

        System.out.println("Final Balance: " + balance);

        System.out.println();

        System.out.println("Current Account Details");

        double currentBalance = 10000;
        double currentDeposit = 3000;
        double currentWithdraw = 4000;

        System.out.println("Account Number: 102");
        System.out.println("Account Holder: " + name);

        currentBalance = currentBalance + currentDeposit;
        System.out.println("After Deposit: " + currentBalance);

        if (currentBalance >= currentWithdraw) {
            currentBalance = currentBalance - currentWithdraw;
            System.out.println("After Withdrawal: " + currentBalance);
        } else {
            System.out.println("Insufficient Balance");
        }

        System.out.println("Final Balance: " + currentBalance);
    }
}
