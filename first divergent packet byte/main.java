import java.util.Arrays;

public class PacketCheck {

    static int firstDiffIndex(
        byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40};
        byte[] replica = {10, 20, 35, 40};

        int result = firstDiffIndex(primary, replica);

        System.out.println("Mismatch Index: " + result);

        byte[] a = {1, 2, 3};
        byte[] b = {1, 2, 3};

        System.out.println(
            "Identical Arrays: " +
            firstDiffIndex(a, b));
    }
}