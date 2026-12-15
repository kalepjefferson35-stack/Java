import java.util.Arrays;

class computeDailyBalance {

    static double[] computeDailyBalances(double initialCapital, double[] factors) {

        double balance[] = Arrays.stream(factors)
                .map(f -> f * initialCapital)
                .toArray();

        boolean valid = Arrays.stream(balance)
                .allMatch(Double::isFinite);

        if (!valid || !Double.isFinite(initialCapital)) {
            throw new IllegalArgumentException("Invalid values");
        }

        Arrays.parallelPrefix(balance, (a, b) -> a * b);

        return balance;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;

        double factors[] = {1.01, 0.99, 1.02};

        double result[] = computeDailyBalances(initialCapital, factors);

        System.out.println(Arrays.toString(result));
    }
}