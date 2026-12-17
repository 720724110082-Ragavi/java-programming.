import java.util.Arrays;

public class InsertionLookup {

    static int findOrInsertionSlot(
        long[] timestamps, int fromIndex,
        int toIndex, long targetKey) {

        if (fromIndex < 0 ||
            toIndex > timestamps.length ||
            fromIndex > toIndex) {

            throw new IllegalArgumentException(
                "Invalid search range");
        }

        int result = Arrays.binarySearch(
            timestamps, fromIndex, toIndex, targetKey);

        if (result >= 0) {
            return result;
        }

        return -result - 1;
    }

    public static void main(String[] args) {

        long[] timestamps = {10, 20, 30, 40, 50, 60};

        int result = findOrInsertionSlot(
            timestamps, 1, 5, 35);

        System.out.println("Insertion Index: " + result);
    }
}