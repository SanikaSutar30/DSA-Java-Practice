package _17_dynamicprogramming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** LeetCode 300: Longest Increasing Subsequence (strictly increasing). */
public class _8_LongestIncreasingSubsequence {

    public static int bruteForce(int[] nums) {
        // Approach 1 — Brute Force (Generate All Subsequences)
        return generate(nums, 0, new ArrayList<>());
    }

    private static int generate(int[] nums, int i, List<Integer> current) {
        // Check the generated subsequence at the base case.
        if (i == nums.length) {
            for (int j = 1; j < current.size(); j++) {
                if (current.get(j) <= current.get(j - 1)) return 0;
            }
            return current.size();
        }

        // Pick current element.
        current.add(nums[i]);
        int pick = generate(nums, i + 1, current);

        // Backtrack and skip current element.
        current.remove(current.size() - 1);
        int notPick = generate(nums, i + 1, current);
        return Math.max(pick, notPick);
    }
    // TC: O(N * 2^N), Auxiliary SC: O(N).

    public static int recursion(int[] nums) {
        // Approach 2 — Pick / Not Pick Recursion
        return solve(nums, 0, -1);
    }

    private static int solve(int[] nums, int i, int prev) {
        if (i == nums.length) return 0;

        // Skip current element.
        int notPick = solve(nums, i + 1, prev);

        // Pick only if the sequence remains strictly increasing.
        int pick = 0;
        if (prev == -1 || nums[i] > nums[prev]) {
            pick = 1 + solve(nums, i + 1, i);
        }
        return Math.max(pick, notPick);
    }
    // TC: O(2^N), Auxiliary SC: O(N) recursion stack.

    public static int memoization(int[] nums) {
        // Approach 3 — Using Recursion + 2D Memoization
        int n = nums.length;
        int[][] dp = new int[n][n + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solveMemo(nums, 0, -1, dp);
    }

    private static int solveMemo(int[] nums, int i, int prev, int[][] dp) {
        if (i == nums.length) return 0;

        // Shift prev by one to accommodate prev = -1.
        if (dp[i][prev + 1] != -1) return dp[i][prev + 1];

        int notPick = solveMemo(nums, i + 1, prev, dp);
        int pick = 0;
        if (prev == -1 || nums[i] > nums[prev]) {
            pick = 1 + solveMemo(nums, i + 1, i, dp);
        }

        // Cache the result.
        return dp[i][prev + 1] = Math.max(pick, notPick);
    }
    // TC: O(N^2), Auxiliary SC: O(N^2), including O(N) recursion stack.

    public static int tabulation(int[] nums) {
        // Approach 4 — Using 2D DP Tabulation
        int n = nums.length;
        int[][] dp = new int[n + 1][n + 1];

        // Process rows from bottom to top.
        for (int i = n - 1; i >= 0; i--) {
            for (int prev = i - 1; prev >= -1; prev--) {
                int notPick = dp[i + 1][prev + 1];
                int pick = 0;

                if (prev == -1 || nums[i] > nums[prev]) {
                    pick = 1 + dp[i + 1][i + 1];
                }

                dp[i][prev + 1] = Math.max(pick, notPick);
            }
        }
        return dp[0][0];
    }
    // TC: O(N^2), Auxiliary SC: O(N^2).

    public static int spaceOptimizedTabulation(int[] nums) {
        // Approach 5 — Using Space-Optimized DP Tabulation
        int n = nums.length;
        int[] next = new int[n + 1];

        // Only the next row is required.
        for (int i = n - 1; i >= 0; i--) {
            int[] curr = new int[n + 1];
            for (int prev = i - 1; prev >= -1; prev--) {
                int notPick = next[prev + 1];
                int pick = 0;

                if (prev == -1 || nums[i] > nums[prev]) {
                    pick = 1 + next[i + 1];
                }

                curr[prev + 1] = Math.max(pick, notPick);
            }
            // Current row becomes the next row.
            next = curr;
        }
        return next[0];
    }
    // TC: O(N^2), Auxiliary SC: O(N) peak live space.

    public static int dynamicProgramming(int[] nums) {
        // Approach 6 — Using 1D Dynamic Programming
        int n = nums.length;
        int[] dp = new int[n];

        // dp[i] = LIS length ending at index i.
        Arrays.fill(dp, 1);
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                // Extend the increasing subsequence ending at j.
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        return maxLen;
    }
    // TC: O(N^2), Auxiliary SC: O(N).

    public static int dynamicProgrammingZeroInit(int[] nums) {
        // Approach 6 (Variant) — Using 1D DP with Zero Initialization
        int n = nums.length;
        if (n == 0) return 0;

        // dp[i] stores the LIS length ending at i minus one.
        int[] dp = new int[n];

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }

        int maxLen = 0;
        for (int len : dp) maxLen = Math.max(maxLen, len);

        // Restore the initial element omitted by zero initialization.
        return maxLen + 1;
    }
    // TC: O(N^2), Auxiliary SC: O(N).

    public static int binarySearch(int[] nums) {
        // Approach 7 — Using Binary Search + Patience Sorting (Optimal)
        int[] tails = new int[nums.length];
        int size = 0;

        // tails[k] = minimum possible ending value for length k + 1.
        for (int num : nums) {
            int left = 0;
            int right = size;

            // Lower bound: first element greater than or equal to num.
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            // Replace an ending value or append a new one.
            tails[left] = num;
            if (left == size) size++;
        }

        // The tails array is not necessarily an actual subsequence.
        return size;
    }
    // TC: O(N log N), Auxiliary SC: O(N).

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected
                    + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {10, 9, 2, 5, 3, 7, 101, 18},
                {0, 1, 0, 3, 2, 3},
                {7, 7, 7, 7, 7, 7, 7},
                {3, 4, -1, 0, 6, 2, 3},
                {3, 1, 2},
                {1, 2, 3, 4, 5},
                {5, 4, 3, 2, 1},
                {-5, -3, -4, -2, -1},
                {2, 3, 4, 1},
                {5},
                {Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
                {}
        };
        int[] expected = {4, 4, 1, 4, 2, 5, 1, 4, 3, 1, 3, 0};

        // Small cases: compare all seven approaches and the extra DP variant.
        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            check("Pick / not pick", recursion(nums), expected[i]);
            check("Memoization", memoization(nums), expected[i]);
            check("2D tabulation", tabulation(nums), expected[i]);
            check("Space-optimized tabulation", spaceOptimizedTabulation(nums), expected[i]);
            check("1D DP", dynamicProgramming(nums), expected[i]);
            check("1D DP zero initialization", dynamicProgrammingZeroInit(nums), expected[i]);
            check("Binary search", binarySearch(nums), expected[i]);
        }

        // Large cases: exercise the iterative approaches.
        int[] increasing = new int[2500];
        for (int i = 0; i < increasing.length; i++) increasing[i] = i;
        check("Large 2D tabulation", tabulation(increasing), increasing.length);
        check("Large space-optimized tabulation", spaceOptimizedTabulation(increasing), increasing.length);
        check("Large 1D DP", dynamicProgramming(increasing), increasing.length);
        check("Large 1D DP zero initialization", dynamicProgrammingZeroInit(increasing), increasing.length);
        check("Large binary search", binarySearch(increasing), increasing.length);

        System.out.println("\nAll 101 checks passed.");
    }
}
