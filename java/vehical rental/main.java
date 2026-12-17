class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        this("Not Updated", "Not Updated", 0);
    }

    Vehicle(String registrationNumber,
            String brand, double rentPerDay) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;

        System.out.println("Vehicle Constructor");
    }

    Vehicle(Vehicle v) {
        this(v.registrationNumber, v.brand, v.rentPerDay);
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        seats = 0;
        ac = false;
        System.out.println("Car Constructor");
    }

    Car(String reg, String brand, double rent,
        int seats, boolean ac) {
        super(reg, brand, rent);
        this.seats = seats;
        this.ac = ac;

        System.out.println("Car Constructor");
    }

    Car(Car c) {
        super(c);
        this.seats = c.seats;
        this.ac = c.ac;
        System.out.println("Car Copy Constructor");
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total += total * 0.10;
        }

        return total;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Rent: " + calculateRent(5));
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Car c1 = new Car(
            "TN45AB1234", "Hyundai", 1000, 5, true
        );

        System.out.println("\nOriginal Car:");
        c1.display();

        Car c2 = new Car(c1);

        System.out.println("\nCopied Car:");
        c2.display();

        Car c3 = new Car();
    }
}