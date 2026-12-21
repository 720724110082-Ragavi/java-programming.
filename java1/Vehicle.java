
public class Vehicle {

    public static void main(String[] args) {

        final int carNumber = 101;
        final int bikeNumber = 102;

        String name = "Ragavi";

        double carRate = 2000;
        int carDays = 3;

        double bikeRate = 500;
        int bikeDays = 2;

        System.out.println("Car Rental Details");
        System.out.println("Customer Name: " + name);
        System.out.println("Registration Number: " + carNumber);
        System.out.println("Rental Rate: " + carRate);
        System.out.println("Number of Days: " + carDays);

        double carAmount = carRate * carDays;
        System.out.println("Total Rental Amount: " + carAmount);

        System.out.println();

        System.out.println("Bike Rental Details");
        System.out.println("Customer Name: " + name);
        System.out.println("Registration Number: " + bikeNumber);
        System.out.println("Rental Rate: " + bikeRate);
        System.out.println("Number of Days: " + bikeDays);

        double bikeAmount = bikeRate * bikeDays;
        System.out.println("Total Rental Amount: " + bikeAmount);
    }
}


