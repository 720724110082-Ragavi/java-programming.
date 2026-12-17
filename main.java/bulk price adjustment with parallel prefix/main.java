import java.util.Arrays;

public class PriceAdjustment {

    static double[] computeDailyBalances(
        double initialCapital, double[] factors) {

        double[] result = factors.clone();

        Arrays.parallelPrefix(result, (a, b) -> a * b);

        Arrays.stream(result).forEach(value -> {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException(
                    "Invalid financial value");
            }
        });

        for (int i = 0; i < result.length; i++) {
            result[i] *= initialCapital;
        }

        return result;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] balances =
            computeDailyBalances(initialCapital, factors);

        System.out.println(
            "Daily Balances: " + Arrays.toString(balances));
    }
}