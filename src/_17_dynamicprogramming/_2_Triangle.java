package _17_dynamicprogramming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** LeetCode 120: Triangle. */
public class _2_Triangle {

    // Approach 1: Brute force recursion (small inputs only).
    // TC: O(2^n), SC: O(n) recursion stack, where n is the number of rows.
    public static int bruteForce(List<List<Integer>> triangle) {
        return recurse(triangle, 0, 0);
    }

    private static int recurse(List<List<Integer>> triangle, int row, int col) {
        if (row == triangle.size() - 1) {
            return triangle.get(row).get(col);
        }

        int down = recurse(triangle, row + 1, col);
        int diagonal = recurse(triangle, row + 1, col + 1);
        return triangle.get(row).get(col) + Math.min(down, diagonal);
    }

    // Approach 2: Recursion + memoization.
    // TC: O(n^2), SC: O(n^2) including the DP array and recursion stack.
    public static int memoization(List<List<Integer>> triangle) {
        int n = triangle.size();
        Integer[][] dp = new Integer[n][n];
        return solve(triangle, 0, 0, dp);
    }

    private static int solve(List<List<Integer>> triangle, int row, int col,
                             Integer[][] dp) {
        if (row == triangle.size() - 1) {
            return triangle.get(row).get(col);
        }

        // Use null rather than -1, which may be a valid path sum.
        if (dp[row][col] != null) {
            return dp[row][col];
        }

        int down = solve(triangle, row + 1, col, dp);
        int diagonal = solve(triangle, row + 1, col + 1, dp);
        dp[row][col] = triangle.get(row).get(col) + Math.min(down, diagonal);
        return dp[row][col];
    }

    // Approach 3: Top-down tabulation (minimum sum from the top).
    // TC: O(n^2), SC: O(n^2).
    public static int topDownTabulation(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[n][n];
        dp[0][0] = triangle.get(0).get(0);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                int value = triangle.get(i).get(j);

                if (j == 0) {
                    // Left edge: one parent directly above.
                    dp[i][j] = value + dp[i - 1][j];
                } else if (j == i) {
                    // Right edge: one parent diagonally above.
                    dp[i][j] = value + dp[i - 1][j - 1];
                } else {
                    // Middle: select the better of two parents.
                    dp[i][j] = value + Math.min(dp[i - 1][j - 1], dp[i - 1][j]);
                }
            }
        }

        int answer = dp[n - 1][0];
        for (int j = 1; j < n; j++) {
            answer = Math.min(answer, dp[n - 1][j]);
        }
        return answer;
    }

    // Approach 4: Bottom-up tabulation (minimum sum to the bottom).
    // TC: O(n^2), SC: O(n^2).
    public static int bottomUpTabulation(List<List<Integer>> triangle) {
        int n = triangle.size();
        // An additional zero-filled row handles the base case.
        int[][] dp = new int[n + 1][n + 1];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                dp[i][j] = triangle.get(i).get(j)
                        + Math.min(dp[i + 1][j], dp[i + 1][j + 1]);
            }
        }
        return dp[0][0];
    }

    // Approach 5: Space-optimized DP (recommended; preserves input).
    // TC: O(n^2), SC: O(n).
    public static int spaceOptimized(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            // Left-to-right traversal preserves the old value of dp[j + 1].
            for (int j = 0; j <= i; j++) {
                dp[j] = triangle.get(i).get(j) + Math.min(dp[j], dp[j + 1]);
            }
        }
        return dp[0];
    }

    // Approach 6: In-place DP (requires mutable rows; modifies input).
    // TC: O(n^2), SC: O(1) auxiliary space.
    public static int inPlaceDP(List<List<Integer>> triangle) {
        int n = triangle.size();

        // Last row already contains its minimum path sums.
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                int down = triangle.get(i + 1).get(j);
                int diagonal = triangle.get(i + 1).get(j + 1);
                int minSum = triangle.get(i).get(j) + Math.min(down, diagonal);
                triangle.get(i).set(j, minSum);
            }
        }
        return triangle.get(0).get(0);
    }

    private static List<List<Integer>> toTriangle(int[][] values) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int[] row : values) {
            List<Integer> list = new ArrayList<>();
            for (int value : row) {
                list.add(value);
            }
            triangle.add(list);
        }
        return triangle;
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected
                    + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][][] inputs = {
                {{2}, {3, 4}, {6, 5, 7}, {4, 1, 8, 3}},
                {{2}, {1, 3}, {8, 9, 1}, {4, 1, 8, 3}},
                {{-10}},
                {{0}},
                {{1}, {2, 3}},
                {{-1}, {2, 3}, {1, -1, -3}},
                {{0}, {0, 0}, {0, 0, 0}},
                {{5}, {-100, 1}, {100, 100, -200}},
                {{-1}, {-1, -1}, {-1, -1, -1}}
        };
        int[] expected = {11, 9, -10, 0, 3, -1, 0, -194, -3};

        for (int i = 0; i < inputs.length; i++) {
            List<List<Integer>> triangle = toTriangle(inputs[i]);
            System.out.println("\nTest " + (i + 1) + ": "
                    + Arrays.deepToString(inputs[i]));

            check("Brute force", bruteForce(triangle), expected[i]);
            check("Memoization", memoization(triangle), expected[i]);
            check("Top-down tabulation", topDownTabulation(triangle), expected[i]);
            check("Bottom-up tabulation", bottomUpTabulation(triangle), expected[i]);
            check("Space-optimized DP", spaceOptimized(triangle), expected[i]);
            // Pass a fresh mutable triangle because this method changes its values.
            check("In-place DP", inPlaceDP(toTriangle(inputs[i])), expected[i]);
        }

        System.out.println("\nAll 54 checks passed.");
    }
}
