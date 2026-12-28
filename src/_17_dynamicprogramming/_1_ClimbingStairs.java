package _17_dynamicprogramming;

import java.util.Arrays;

/** LeetCode 70: Climbing Stairs (1 <= n <= 45). */
public class _1_ClimbingStairs {

    // Approach 1: Brute force recursion (small inputs only).
    // TC: O(2^n) upper bound, SC: O(n) recursion stack.
    public static int bruteForce(int n) {
        if (n <= 1) {
            return 1;
        }
        return bruteForce(n - 1) + bruteForce(n - 2);
    }

    // Approach 2: Memoization (top-down DP).
    // TC: O(n), SC: O(n) DP array and recursion stack.
    public static int memoization(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return solve(n, dp);
    }

    private static int solve(int n, int[] dp) {
        if (n <= 1) {
            return 1;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        // Store the result to avoid repeated calculations.
        dp[n] = solve(n - 1, dp) + solve(n - 2, dp);
        return dp[n];
    }

    // Approach 3: Tabulation (bottom-up DP).
    // TC: O(n), SC: O(n).
    public static int tabulation(int n) {
        if (n <= 1) {
            return 1;
        }
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    // Approach 4: Space-optimized DP (recommended for assessments).
    // TC: O(n), SC: O(1).
    public static int spaceOptimized(int n) {
        int prev2 = 1;
        int prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    // Approach 5: Mathematical combinations.
    // Sum C(n - k, k) over all possible counts k of two-step moves.
    // TC: O(n), SC: O(1).
    public static int mathematicalCombinations(int n) {
        long ways = 1;
        long combination = 1;

        for (int k = 0; k < n / 2; k++) {
            // Derive the next combination from the previous one.
            combination = combination * (n - 2 * k)
                    * (n - 2 * k - 1)
                    / ((long) (k + 1) * (n - k));
            ways += combination;
        }
        return (int) ways;
    }

    // Approach 6: Iterative matrix exponentiation.
    // TC: O(log n), SC: O(1) fixed-size matrices.
    public static int matrixExponentiation(int n) {
        long[][] base = {{1, 1}, {1, 0}};
        long[][] result = {{1, 0}, {0, 1}};

        while (n > 0) {
            if (n % 2 == 1) {
                result = multiply(result, base);
            }
            n /= 2;
            if (n > 0) {
                base = multiply(base, base);
            }
        }

        // M^n[0][0] = F(n + 1).
        return (int) result[0][0];
    }

    private static long[][] multiply(long[][] a, long[][] b) {
        long[][] result = new long[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    // Approach 7: Fibonacci fast doubling.
    // TC: O(log n), SC: O(log n) recursion stack.
    public static int fastDoubling(int n) {
        return (int) fib(n + 1)[0];
    }

    // Returns {F(n), F(n + 1)}.
    private static long[] fib(int n) {
        if (n == 0) {
            return new long[]{0, 1};
        }

        long[] pair = fib(n / 2);
        long a = pair[0];
        long b = pair[1];

        long c = a * (2 * b - a);
        long d = a * a + b * b;

        if (n % 2 == 0) {
            return new long[]{c, d};
        }
        return new long[]{d, c + d};
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected
                    + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[] inputs = {1, 2, 3, 4, 5, 10, 20, 30, 45};
        int[] expected = {1, 2, 3, 5, 8, 89, 10946, 1346269, 1836311903};

        for (int i = 0; i < inputs.length; i++) {
            int n = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": n = " + n);

            // Avoid exponential runtime on large inputs.
            if (n <= 20) {
                check("Brute force", bruteForce(n), expected[i]);
            }
            check("Memoization", memoization(n), expected[i]);
            check("Tabulation", tabulation(n), expected[i]);
            check("Space-optimized DP", spaceOptimized(n), expected[i]);
            check("Mathematical combinations", mathematicalCombinations(n), expected[i]);
            check("Matrix exponentiation", matrixExponentiation(n), expected[i]);
            check("Fast doubling", fastDoubling(n), expected[i]);
        }

        System.out.println("\nAll 61 checks passed.");
    }
}
