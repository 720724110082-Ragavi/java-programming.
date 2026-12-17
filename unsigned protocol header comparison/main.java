import java.util.Arrays;

public class UnsignedComparison {

    static int compareUnsignedHeaders(
        byte[] left, byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        System.out.println(
            "200 vs 50: " +
            compareUnsignedHeaders(a, b));

        System.out.println(
            "200 vs 127: " +
            compareUnsignedHeaders(a, c));

        System.out.println(
            "50 vs 127: " +
            compareUnsignedHeaders(b, c));
    }
}