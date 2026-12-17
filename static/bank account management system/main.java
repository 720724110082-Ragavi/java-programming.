class Bank {
    static double interestRate = 6.0;

    int accountNumber;
    double balance;

    Bank(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void changeRate(double rate) {
        interestRate = rate;
    }

    static double calculateInterest(double balance) {
        return balance * interestRate / 100;
    }

    void display() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " +
            calculateInterest(balance));
    }

    public static void main(String[] args) {
        Bank b1 = new Bank(101, 10000);
        Bank b2 = new Bank(102, 20000);
        Bank b3 = new Bank(103, 30000);

        System.out.println("Initial Interest Rate: " + interestRate);

        b1.display();
        b2.display();
        b3.display();

        changeRate(8.0);

        System.out.println("\nUpdated Interest Rate: " + interestRate);

        b1.display();
        b2.display();
        b3.display();
    }
}