class Vehicle {
    static int count = 0;

    int registrationNumber;
    String type;

    Vehicle(int number, String type) {
        count++;
        registrationNumber = number;
        this.type = type;
    }

    static void compare(String type1, String type2) {
        if (type1.equals(type2)) {
            System.out.println("Same Category");
        } else {
            System.out.println("Different Category");
        }
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + type);
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle(101, "Car");
        Vehicle v2 = new Vehicle(102, "Bike");
        Vehicle v3 = new Vehicle(103, "Car");

        v1.display();
        v2.display();
        v3.display();

        System.out.println("Total Vehicles: " + count);

        compare(v1.type, v2.type);
        compare(v1.type, v3.type);
    }
}