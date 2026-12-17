class Product {
    static double tax = 18.0;

    int productId;
    String name;
    double price;

    Product(int id, String name, double price) {
        productId = id;
        this.name = name;
        this.price = price;
    }

    static void changeTax(double newTax) {
        tax = newTax;
    }

    static double calculatePrice(double price) {
        return price + (price * tax / 100);
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: " + price);
        System.out.println("Final Price: " +
            calculatePrice(price));
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Tablet", 15000);

        System.out.println("Initial Tax: " + tax + "%");

        p1.display();
        p2.display();
        p3.display();

        changeTax(12.0);

        System.out.println("\nUpdated Tax: " + tax + "%");

        p1.display();
        p2.display();
        p3.display();
    }
}