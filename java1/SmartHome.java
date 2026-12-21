
public class SmartHome {

    public static void main(String[] args) {

        final int lightId = 101;
        final int fanId = 102;
        final int acId = 103;

        String name = "Ragavi";

        System.out.println("Smart Home Automation");

        // Light
        System.out.println("\nLight Details");
        System.out.println("Device ID: " + lightId);
        System.out.println("Owner Name: " + name);
        System.out.println("Light is ON");
        System.out.println("Light is OFF");

        // Fan
        System.out.println("\nFan Details");
        System.out.println("Device ID: " + fanId);
        System.out.println("Owner Name: " + name);
        System.out.println("Fan is ON");
        System.out.println("Fan is OFF");

        // Air Conditioner
        System.out.println("\nAir Conditioner Details");
        System.out.println("Device ID: " + acId);
        System.out.println("Owner Name: " + name);
        System.out.println("Air Conditioner is ON");
        System.out.println("Air Conditioner is OFF");
    }
}
