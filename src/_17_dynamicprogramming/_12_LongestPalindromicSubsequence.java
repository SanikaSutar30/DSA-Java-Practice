package _17_dynamicprogramming;

import java.util.Arrays;

/** LeetCode 516: Find the length of the longest palindromic subsequence. */
public class _12_LongestPalindromicSubsequence {

    public static int bruteForce(String s) {
        // Approach 1 — Generate All Subsequences Using Recursion and Backtracking
        return generate(s, 0, new StringBuilder());
    }

    private static int generate(String s, int i, StringBuilder current) {
        // Check the generated subsequence at the base case.
        if (i == s.length()) {
            return isPalindrome(current) ? current.length() : 0;
        }

        // Pick current character.
        current.append(s.charAt(i));
        int pick = generate(s, i + 1, current);

        // Backtrack and skip current character.
        current.deleteCharAt(current.length() - 1);
        int notPick = generate(s, i + 1, current);
        return Math.max(pick, notPick);
    }

    private static boolean isPalindrome(StringBuilder current) {
        int left = 0, right = current.length() - 1;
        while (left < right) {
            if (current.charAt(left) != current.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
    // TC: O(N * 2^N), Auxiliary SC: O(N) including recursion stack.

    public static int recursion(String s) {
        // Approach 2 — Two-Pointer Recursion
        return solve(s, 0, s.length() - 1);
    }

    private static int solve(String s, int left, int right) {
        // Empty interval or single character.
        if (left > right) return 0;
        if (left == right) return 1;

        // Include matching characters at both ends.
        if (s.charAt(left) == s.charAt(right)) {
            return 2 + solve(s, left + 1, right - 1);
        }

        // Skip either the left or right character.
        int skipLeft = solve(s, left + 1, right);
        int skipRight = solve(s, left, right - 1);
        return Math.max(skipLeft, skipRight);
    }
    // TC: O(2^N), Auxiliary SC: O(N) recursion stack.

    public static int memoization(String s) {
        // Approach 3 — Recursion + Memoization Using 2D DP Array
        int n = s.length();
        int[][] dp = new int[n][n];

        // Initialize unvisited states.
        for (int[] row : dp) Arrays.fill(row, -1);
        return solveMemo(s, 0, n - 1, dp);
    }

    private static int solveMemo(String s, int left, int right, int[][] dp) {
        // Check base cases before accessing the DP array.
        if (left > right) return 0;
        if (left == right) return 1;

        // Reuse previously calculated results.
        if (dp[left][right] != -1) return dp[left][right];

        if (s.charAt(left) == s.charAt(right)) {
            return dp[left][right] = 2 + solveMemo(s, left + 1, right - 1, dp);
        }

        int skipLeft = solveMemo(s, left + 1, right, dp);
        int skipRight = solveMemo(s, left, right - 1, dp);

        // Store the best length for this interval.
        return dp[left][right] = Math.max(skipLeft, skipRight);
    }
    // TC: O(N^2), Auxiliary SC: O(N^2) including O(N) recursion stack.

    public static int intervalDP(String s) {
        // Approach 4 — Bottom-Up Dynamic Programming Using 2D Interval DP
        int n = s.length();
        if (n == 0) return 0;
        int[][] dp = new int[n][n];

        // Each single character is a palindrome of length one.
        for (int i = 0; i < n; i++) dp[i][i] = 1;

        // Process starting indices backward and ending indices forward.
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    // Empty inner intervals have the default value zero.
                    dp[i][j] = 2 + dp[i + 1][j - 1];
                } else {
                    // Skip either endpoint.
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }
    // TC: O(N^2), Auxiliary SC: O(N^2).

    public static int lcs(String s) {
        // Approach 5 — Using Longest Common Subsequence
        // LPS length equals the LCS length of s and its reverse.
        // An arbitrary reconstructed LCS need not itself be a palindrome.
        String reversed = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int[][] dp = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == reversed.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[n][n];
    }
    // TC: O(N^2), Auxiliary SC: O(N^2).

    public static int spaceOptimizedLCS(String s) {
        // Approach 6 — Space-Optimized LCS Using Two 1D Arrays
        String reversed = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            // LCS with an empty string is zero.
            curr[0] = 0;
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == reversed.charAt(j - 1)) {
                    curr[j] = 1 + prev[j - 1];
                } else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }

            // Reuse both separate DP rows.
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }
        return prev[n];
    }
    // TC: O(N^2), Auxiliary SC: O(N) including reversed string.

    public static int spaceOptimizedIntervalDP(String s) {
        // Approach 7 — Space-Optimized Interval DP Using Single 1D Array
        int n = s.length();
        if (n == 0) return 0;
        int[] dp = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            // A single character has palindrome length one.
            dp[i] = 1;
            int diagonal = 0;

            for (int j = i + 1; j < n; j++) {
                // Preserve the old value dp[i+1][j].
                int temp = dp[j];

                if (s.charAt(i) == s.charAt(j)) {
                    // diagonal = dp[i+1][j-1].
                    dp[j] = 2 + diagonal;
                } else {
                    // Old dp[j] skips left; updated dp[j-1] skips right.
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }

                // Old value becomes the diagonal for the next column.
                diagonal = temp;
            }
        }
        return dp[n - 1];
    }
    // TC: O(N^2), Auxiliary SC: O(N).

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        String[] inputs = {
                "bbbab", "cbbd", "racecar", "abcde", "a", "", "aaaa",
                "ab", "aba", "abba", "agbdba", "character", "aabaa", "babad"
        };
        int[] expected = {4, 2, 7, 1, 1, 0, 4, 1, 3, 4, 5, 5, 5, 3};

        // Small cases: compare every approach against expected output.
        for (int i = 0; i < inputs.length; i++) {
            String s = inputs[i];
            System.out.println("\nInput: " + s);
            check("Brute force", bruteForce(s), expected[i]);
            check("Two-pointer recursion", recursion(s), expected[i]);
            check("Memoization", memoization(s), expected[i]);
            check("2D interval DP", intervalDP(s), expected[i]);
            check("LCS", lcs(s), expected[i]);
            check("Two-row LCS", spaceOptimizedLCS(s), expected[i]);
            check("Single-array interval DP", spaceOptimizedIntervalDP(s), expected[i]);
        }

        // Large cases: avoid exponential recursive approaches.
        String large = "a".repeat(499) + "b" + "a".repeat(500);
        check("Large interval DP", intervalDP(large), 999);
        check("Large LCS", lcs(large), 999);
        check("Large two-row LCS", spaceOptimizedLCS(large), 999);
        check("Large single-array interval DP", spaceOptimizedIntervalDP(large), 999);
    }
}
