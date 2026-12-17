class ShoppingCart {
    static int totalProducts = 0;

    String customerName;
    int cartCount = 0;

    ShoppingCart(String name) {
        customerName = name;
    }

    void addProduct(int quantity) {
        cartCount += quantity;
        totalProducts += quantity;
    }

    void display() {
        System.out.println("Customer: " + customerName);
        System.out.println("Cart Products: " + cartCount);
    }

    public static void main(String[] args) {
        ShoppingCart c1 = new ShoppingCart("Ravi");
        ShoppingCart c2 = new ShoppingCart("Priya");
        ShoppingCart c3 = new ShoppingCart("Arun");

        c1.addProduct(3);
        c2.addProduct(2);
        c3.addProduct(4);

        c1.display();
        c2.display();
        c3.display();

        System.out.println("Overall Products: " + totalProducts);
    }
}