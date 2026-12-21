
public class Robot {

    public static void main(String[] args) {

        final int navigationId = 101;
        final int detectionId = 102;
        final int obstacleId = 103;

        String name = "Ragavi";

        // Navigation
        System.out.println("Navigation Module");
        System.out.println("Module ID: " + navigationId);
        System.out.println("Robot Name: " + name);
        System.out.println("Initialization: Successful");
        System.out.println("Operation: Navigation Started");

        System.out.println();

        // Object Detection
        System.out.println("Object Detection Module");
        System.out.println("Module ID: " + detectionId);
        System.out.println("Robot Name: " + name);
        System.out.println("Initialization: Successful");
        System.out.println("Operation: Object Detection Started");

        System.out.println();

        // Obstacle Avoidance
        System.out.println("Obstacle Avoidance Module");
        System.out.println("Module ID: " + obstacleId);
        System.out.println("Robot Name: " + name);
        System.out.println("Initialization: Successful");
        System.out.println("Operation: Obstacle Avoidance Started");
    }
}
