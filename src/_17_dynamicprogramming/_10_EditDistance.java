package _17_dynamicprogramming;

import java.util.Arrays;

/** LeetCode 72: Minimum insertions, deletions, and replacements. */
public class _10_EditDistance {

    public static int bruteForce(String word1, String word2) {
        // Approach 1 — Brute Force Using Recursion
        return solve(word1, word2, 0, 0);
    }

    private static int solve(String a, String b, int i, int j) {
        // Insert or delete all remaining characters.
        if (i == a.length()) return b.length() - j;
        if (j == b.length()) return a.length() - i;

        // Matching characters require no operation.
        if (a.charAt(i) == b.charAt(j)) return solve(a, b, i + 1, j + 1);

        int insert = solve(a, b, i, j + 1);
        int delete = solve(a, b, i + 1, j);
        int replace = solve(a, b, i + 1, j + 1);
        return 1 + Math.min(insert, Math.min(delete, replace));
    }
    // TC: O(3^(M+N)) upper bound, Auxiliary SC: O(M+N).

    public static int memoization(String word1, String word2) {
        // Approach 2 — Recursion + Memoization Using 2D DP Array
        int[][] dp = new int[word1.length()][word2.length()];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solveMemo(word1, word2, 0, 0, dp);
    }

    private static int solveMemo(String a, String b, int i, int j, int[][] dp) {
        // Base cases before accessing the DP array.
        if (i == a.length()) return b.length() - j;
        if (j == b.length()) return a.length() - i;

        // Reuse computed results.
        if (dp[i][j] != -1) return dp[i][j];

        if (a.charAt(i) == b.charAt(j)) {
            return dp[i][j] = solveMemo(a, b, i + 1, j + 1, dp);
        }

        int insert = solveMemo(a, b, i, j + 1, dp);
        int delete = solveMemo(a, b, i + 1, j, dp);
        int replace = solveMemo(a, b, i + 1, j + 1, dp);

        // Store minimum cost.
        return dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
    }
    // TC: O((M+1)*(N+1)), Auxiliary SC: O(M*N + M + N + 1).

    public static int tabulation(String word1, String word2) {
        // Approach 3 — Bottom-Up DP Using 2D Tabulation
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        // Initialize first column and row, including the last index.
        for (int i = 1; i <= m; i++) dp[i][0] = i;
        for (int j = 1; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // Replace, delete, or insert.
                    int topLeft = dp[i - 1][j - 1];
                    int top = dp[i - 1][j];
                    int left = dp[i][j - 1];
                    dp[i][j] = 1 + Math.min(top, Math.min(topLeft, left));
                }
            }
        }
        return dp[m][n];
    }
    // TC: O((M+1)*(N+1)), Auxiliary SC: O((M+1)*(N+1)).

    public static int twoRows(String word1, String word2) {
        // Approach 4 — Space-Optimized DP Using Two 1D Arrays
        int m = word1.length(), n = word2.length();
        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];

        for (int j = 0; j <= n; j++) prev[j] = j;

        for (int i = 1; i <= m; i++) {
            // Delete i characters to obtain the empty string.
            curr[0] = i;
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    curr[j] = prev[j - 1];
                } else {
                    int topLeft = prev[j - 1];
                    int top = prev[j];
                    int left = curr[j - 1];
                    curr[j] = 1 + Math.min(top, Math.min(topLeft, left));
                }
            }
            // Reuse the two separate rows.
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }
        return prev[n];
    }
    // TC: O((M+1)*(N+1)), Auxiliary SC: O(N+1).

    public static int singleRow(String word1, String word2) {
        // Approach 5 — Space-Optimized DP Using Single 1D Array
        // Keep the shorter string along the DP array.
        if (word1.length() < word2.length()) {
            String temp = word1;
            word1 = word2;
            word2 = temp;
        }

        int m = word1.length(), n = word2.length();
        int[] dp = new int[n + 1];
        for (int j = 0; j <= n; j++) dp[j] = j;

        for (int i = 1; i <= m; i++) {
            int diagonal = dp[0];
            dp[0] = i;

            for (int j = 1; j <= n; j++) {
                // Save the old top before overwriting it.
                int top = dp[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = diagonal;
                } else {
                    int replace = diagonal;
                    int delete = top;
                    int insert = dp[j - 1];
                    dp[j] = 1 + Math.min(replace, Math.min(delete, insert));
                }
                // Old top becomes the next diagonal, even on a match.
                diagonal = top;
            }
        }
        return dp[n];
    }
    // TC: O((M+1)*(N+1)), Auxiliary SC: O(min(M,N)+1).

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        String[][] inputs = {
                {"horse", "ros"}, {"intention", "execution"}, {"", "abc"},
                {"abc", ""}, {"", ""}, {"abc", "abc"}, {"a", "b"},
                {"kitten", "sitting"}, {"ab", "cd"}, {"abc", "abcdef"}
        };
        int[] expected = {3, 5, 3, 3, 0, 0, 1, 3, 2, 3};

        for (int i = 0; i < inputs.length; i++) {
            String a = inputs[i][0], b = inputs[i][1];
            System.out.println("\nInput: " + a + ", " + b);
            check("Brute force", bruteForce(a, b), expected[i]);
            check("Memoization", memoization(a, b), expected[i]);
            check("2D tabulation", tabulation(a, b), expected[i]);
            check("Two rows", twoRows(a, b), expected[i]);
            check("Single row", singleRow(a, b), expected[i]);
        }

        // Avoid exponential recursion on large cases.
        String a = "a".repeat(500), b = "b".repeat(500);
        check("Large tabulation", tabulation(a, b), 500);
        check("Large two rows", twoRows(a, b), 500);
        check("Large single row", singleRow(a, b), 500);
    }
}
