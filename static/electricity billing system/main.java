class Electricity {
    static double price = 5.50;

    int consumerNumber;
    int units;

    Electricity(int number, int units) {
        consumerNumber = number;
        this.units = units;
    }

    static void changePrice(double newPrice) {
        price = newPrice;
    }

    static double calculateBill(int units) {
        return units * price;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units: " + units);
        System.out.println("Bill Amount: " + calculateBill(units));
    }

    public static void main(String[] args) {
        Electricity e1 = new Electricity(101, 100);
        Electricity e2 = new Electricity(102, 200);
        Electricity e3 = new Electricity(103, 300);

        System.out.println("Initial Price: " + price);

        e1.display();
        e2.display();
        e3.display();

        changePrice(6.50);

        System.out.println("\nUpdated Price: " + price);

        e1.display();
        e2.display();
        e3.display();
    }
}