
public class CloudStorage {

    public static void main(String[] args) {

        final int maxFileSize = 1000;

        String name = "Ragavi";

        // Image File
        double imageSize = 10;
        double imageRate = 5;

        System.out.println("Image File Details");
        System.out.println("User Name: " + name);
        System.out.println("File Size: " + imageSize + " MB");

        if (imageSize <= maxFileSize) {
            System.out.println("File Validation: Valid");
            System.out.println("Storage Cost: " + (imageSize * imageRate));
        } else {
            System.out.println("File Size Exceeded");
        }

        System.out.println();

        // Video File
        double videoSize = 100;
        double videoRate = 10;

        System.out.println("Video File Details");
        System.out.println("User Name: " + name);
        System.out.println("File Size: " + videoSize + " MB");

        if (videoSize <= maxFileSize) {
            System.out.println("File Validation: Valid");
            System.out.println("Storage Cost: " + (videoSize * videoRate));
        } else {
            System.out.println("File Size Exceeded");
        }

        System.out.println();

        // Document File
        double documentSize = 20;
        double documentRate = 2;

        System.out.println("Document File Details");
        System.out.println("User Name: " + name);
        System.out.println("File Size: " + documentSize + " MB");

        if (documentSize <= maxFileSize) {
            System.out.println("File Validation: Valid");
            System.out.println("Storage Cost: " + (documentSize * documentRate));
        } else {
            System.out.println("File Size Exceeded");
        }
    }
}
