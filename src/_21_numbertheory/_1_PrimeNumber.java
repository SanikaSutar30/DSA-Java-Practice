package _21_numbertheory;

/**
 * Infosys SP/DSE mock practice Q3 (Easy).
 * Check whether a positive integer has exactly two positive factors.
 * Constraints: 1 <= n <= 10^9. Example: 29 -> true.
 */
public class _1_PrimeNumber {

    // Approach 1: Count all factors. Time: O(N); space: O(1).
    public static boolean countFactors(int n) {
        if (n <= 1) return false;
        int count = 0;
        for (long i = 1; i <= n; i++) {
            if (n % i == 0) count++;
        }
        return count == 2;
    }

    // Approach 2: Check divisibility from 2 to n - 1.
    // Worst-case time: O(N); space: O(1).
    public static boolean checkAllDivisors(int n) {
        if (n <= 1) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Approach 3: Check up to n/2. Worst-case time: O(N); space: O(1).
    public static boolean checkHalf(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Approach 4: Square-root trial division using Math.sqrt().
    // Time: O(sqrt(N)); space: O(1).
    public static boolean sqrtApproach(int n) {
        if (n <= 1) return false;
        int limit = (int) Math.sqrt(n);
        for (int i = 2; i <= limit; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Recommended: i <= n / i is equivalent to i*i <= n for positive i
    // and avoids overflow for general int inputs.
    // Time: O(sqrt(N)); space: O(1).
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Approach 5: Skip even divisors. Time: O(sqrt(N)); space: O(1).
    public static boolean skipEven(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i <= n / i; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Approach 6: Prime divisors greater than 3 have the form 6k +/- 1.
    // Time: O(sqrt(N)); space: O(1). Fewer divisibility checks.
    public static boolean sixKApproach(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        for (int i = 5; i <= n / i; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }

    private static void check(boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        int[] inputs = {-7, 0, 1, 2, 3, 4, 9, 17, 25, 29, 49, 97, 121,
                999999937, 1000000000, Integer.MAX_VALUE};
        boolean[] expected = {false, false, false, true, true, false, false,
                true, false, true, false, true, false, true, false, true};
        int checks = 0;
        for (int i = 0; i < inputs.length; i++) {
            int n = inputs[i];
            check(sqrtApproach(n), expected[i]);
            check(isPrime(n), expected[i]);
            check(skipEven(n), expected[i]);
            check(sixKApproach(n), expected[i]);
            checks += 4;
            if (n <= 1000) { // Avoid impractical brute-force runs on large inputs.
                check(countFactors(n), expected[i]);
                check(checkAllDivisors(n), expected[i]);
                check(checkHalf(n), expected[i]);
                checks += 3;
            }
        }
        System.out.println("All " + checks + " checks passed.");
    }
}
