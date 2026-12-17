class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accountNumber, String holderName,
                double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(BankAccount account,
                   double interestRate,
                   double minimumBalance) {
        super(account.accountNumber,
              account.holderName,
              account.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void addInterest() {
        balance += balance * interestRate / 100;
    }
}

public class BankUpgrade {
    public static void main(String[] args) {

        BankAccount b = new BankAccount(
            12345, "Ravi", 10000
        );

        SavingsAccount s =
            new SavingsAccount(b, 5, 2000);

        s.display();

        s.withdraw(3000);
        s.withdraw(6000);

        s.addInterest();

        System.out.println("Final Balance: " + s.balance);
    }
}