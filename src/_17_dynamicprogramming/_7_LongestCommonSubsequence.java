package _17_dynamicprogramming;

import java.util.Arrays;

/** LeetCode 1143: Longest Common Subsequence. */
public class _7_LongestCommonSubsequence {

    // n and m are the lengths of the two strings.
    // Approach 1: Generate subsequences and check with two pointers.
    // TC: O(2^n * (n + m + 1)), SC: O(n + 1).
    public static int bruteForce(String s, String t) {
        return generate(s, t, 0, new StringBuilder());
    }

    private static int generate(String s, String t, int i, StringBuilder current) {
        if (i == s.length()) {
            return isSubsequence(current, t) ? current.length() : 0;
        }

        // Pick the current character.
        current.append(s.charAt(i));
        int pick = generate(s, t, i + 1, current);

        // Backtrack and explore the not-pick branch.
        current.deleteCharAt(current.length() - 1);
        int notPick = generate(s, t, i + 1, current);
        return Math.max(pick, notPick);
    }

    private static boolean isSubsequence(StringBuilder sub, String t) {
        int i = 0, j = 0;
        while (i < sub.length() && j < t.length()) {
            if (sub.charAt(i) == t.charAt(j)) i++;
            j++;
        }
        return i == sub.length();
    }

    // Approach 2: Direct character-matching recursion.
    // TC: O(2^(n + m)) upper bound, SC: O(n + m + 1).
    public static int recursion(String s, String t) {
        return solve(s, t, 0, 0);
    }

    private static int solve(String s, String t, int i, int j) {
        if (i == s.length() || j == t.length()) return 0;
        if (s.charAt(i) == t.charAt(j)) {
            return 1 + solve(s, t, i + 1, j + 1);
        }
        return Math.max(solve(s, t, i + 1, j), solve(s, t, i, j + 1));
    }

    // Approach 3: Top-down memoization of suffix states.
    // TC: O(n * m) for nonempty inputs, SC: O(n * m + n + m).
    public static int memoization(String s, String t) {
        if (s.isEmpty() || t.isEmpty()) return 0;
        int[][] dp = new int[s.length()][t.length()];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solveMemo(s, t, 0, 0, dp);
    }

    private static int solveMemo(String s, String t, int i, int j, int[][] dp) {
        if (i == s.length() || j == t.length()) return 0;
        if (dp[i][j] != -1) return dp[i][j];
        if (s.charAt(i) == t.charAt(j)) {
            return dp[i][j] = 1 + solveMemo(s, t, i + 1, j + 1, dp);
        }
        return dp[i][j] = Math.max(solveMemo(s, t, i + 1, j, dp),
                                   solveMemo(s, t, i, j + 1, dp));
    }

    // Approach 4: Bottom-up 2D tabulation of prefix states.
    // TC: O((n + 1) * (m + 1)), SC: O((n + 1) * (m + 1)).
    public static int tabulation(String s, String t) {
        int n = s.length(), m = t.length();
        int[][] dp = new int[n + 1][m + 1];
        // Empty prefixes have LCS length zero.
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[n][m];
    }

    // Approach 5: Two-row DP.
    // TC: O((n + 1) * (m + 1)), SC: O(m + 1) live auxiliary space.
    public static int twoRowDP(String s, String t) {
        int n = s.length(), m = t.length();
        int[] prev = new int[m + 1];
        for (int i = 1; i <= n; i++) {
            int[] curr = new int[m + 1];
            for (int j = 1; j <= m; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    curr[j] = 1 + prev[j - 1];
                } else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }
            prev = curr;
        }
        return prev[m];
    }

    // Approach 6: Single-row DP + diagonal (recommended space optimization).
    // TC: O(n * m) for nonempty inputs, SC: O(min(n, m) + 1).
    public static int singleRowDP(String s, String t) {
        if (s.length() < t.length()) {
            String temp = s;
            s = t;
            t = temp;
        }
        if (t.isEmpty()) return 0;
        int[] dp = new int[t.length() + 1];
        for (int i = 1; i <= s.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= t.length(); j++) {
                // Save the old top value for the next column's diagonal.
                int temp = dp[j];
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] = 1 + diagonal;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                diagonal = temp;
            }
        }
        return dp[t.length()];
    }

    private static void check(String name, int actual, int expected) {
        if (actual != expected) throw new AssertionError(name + ": expected "
                + expected + ", got " + actual);
        System.out.println(name + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        String[][] inputs = {{"abcde", "ace"}, {"abc", "abc"},
                {"abc", "def"}, {"abcdaf", "acbcf"}, {"", "abc"},
                {"a", ""}, {"aaa", "aa"}, {"ac", "ca"}, {"", ""},
                {"abc", "abcdef"}};
        int[] expected = {3, 3, 0, 4, 0, 0, 2, 1, 0, 3};
        for (int i = 0; i < inputs.length; i++) {
            String s = inputs[i][0], t = inputs[i][1];
            System.out.println("\nTest " + (i + 1) + ": " + s + ", " + t);
            check("Generate subsequences", bruteForce(s, t), expected[i]);
            check("Recursion", recursion(s, t), expected[i]);
            check("Memoization", memoization(s, t), expected[i]);
            check("Tabulation", tabulation(s, t), expected[i]);
            check("Two-row DP", twoRowDP(s, t), expected[i]);
            check("Single-row DP", singleRowDP(s, t), expected[i]);
        }
        // Large cases: avoid exponential recursion and deep stacks.
        String longString = "a".repeat(1000);
        check("Large tabulation", tabulation(longString, longString), 1000);
        check("Large two-row DP", twoRowDP(longString, longString), 1000);
        check("Large single-row DP", singleRowDP(longString, longString), 1000);
        System.out.println("\nAll 63 checks passed.");
    }
}
