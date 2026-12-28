package _17_dynamicprogramming;

import java.util.Arrays;

/** LeetCode 213: House Robber II (circular array). */
public class _4_HouseRobberII {

    // Approach 1: Two copied arrays + tabulation.
    // TC: O(n), SC: O(n).
    public static int twoArraysTabulation(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n == 0 ? 0 : nums[0];

        int[] skipFirstHouse = new int[n - 1];
        int[] skipLastHouse = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            skipLastHouse[i] = nums[i];
            skipFirstHouse[i] = nums[i + 1];
        }

        return Math.max(linearTabulation(skipFirstHouse, 0, n - 2),
                linearTabulation(skipLastHouse, 0, n - 2));
    }

    // Approach 2: Index range + recursion (small inputs only).
    // TC: O(2^n) upper bound, SC: O(n).
    public static int bruteForce(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n == 0 ? 0 : nums[0];
        return Math.max(recurse(nums, 1, n - 1), recurse(nums, 0, n - 2));
    }

    private static int recurse(int[] nums, int start, int end) {
        if (end < start) return 0;
        int pick = nums[end] + recurse(nums, start, end - 2);
        int notPick = recurse(nums, start, end - 1);
        return Math.max(pick, notPick);
    }

    // Approach 3: Index range + memoization.
    // TC: O(n), SC: O(n).
    public static int memoization(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n == 0 ? 0 : nums[0];

        // Different start boundaries require separate caches.
        int[] dp1 = new int[n];
        int[] dp2 = new int[n];
        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        return Math.max(solve(nums, 1, n - 1, dp1),
                solve(nums, 0, n - 2, dp2));
    }

    private static int solve(int[] nums, int start, int end, int[] dp) {
        if (end < start) return 0;
        if (dp[end] != -1) return dp[end];
        int pick = nums[end] + solve(nums, start, end - 2, dp);
        int notPick = solve(nums, start, end - 1, dp);
        return dp[end] = Math.max(pick, notPick);
    }

    // Approach 4: Index range + tabulation (no input array copies).
    // TC: O(n), SC: O(n).
    public static int rangeTabulation(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n == 0 ? 0 : nums[0];
        return Math.max(linearTabulation(nums, 1, n - 1),
                linearTabulation(nums, 0, n - 2));
    }

    private static int linearTabulation(int[] nums, int start, int end) {
        if (start == end) return nums[start];

        int[] dp = new int[nums.length];
        dp[start] = nums[start];
        dp[start + 1] = Math.max(nums[start], nums[start + 1]);

        for (int i = start + 2; i <= end; i++) {
            dp[i] = Math.max(nums[i] + dp[i - 2], dp[i - 1]);
        }
        return dp[end];
    }

    // Approach 5: Index range + space-optimized DP (recommended).
    // TC: O(n), SC: O(1).
    public static int spaceOptimized(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n == 0 ? 0 : nums[0];
        return Math.max(linearOptimized(nums, 1, n - 1),
                linearOptimized(nums, 0, n - 2));
    }

    private static int linearOptimized(int[] nums, int start, int end) {
        int prev2 = 0;
        int prev1 = 0;
        for (int i = start; i <= end; i++) {
            int current = Math.max(nums[i] + prev2, prev1);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    // Approach 6: Index range + two-state take/skip DP.
    // TC: O(n), SC: O(1).
    public static int takeAndSkip(int[] nums) {
        int n = nums.length;
        if (n <= 1) return n == 0 ? 0 : nums[0];
        return Math.max(linearTakeSkip(nums, 1, n - 1),
                linearTakeSkip(nums, 0, n - 2));
    }

    private static int linearTakeSkip(int[] nums, int start, int end) {
        int take = 0;
        int skip = 0;
        for (int i = start; i <= end; i++) {
            int newTake = skip + nums[i];
            int newSkip = Math.max(take, skip);
            take = newTake;
            skip = newSkip;
        }
        return Math.max(take, skip);
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected
                    + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {2, 3, 2}, {1, 2, 3, 1}, {1, 2, 3}, {5}, {1, 2},
                {0, 0, 0}, {5, 1, 1, 5}, {2, 7, 9, 3, 1},
                {100, 1, 1, 100}, {0}, {}
        };
        int[] expected = {3, 4, 3, 5, 2, 0, 6, 11, 101, 0, 0};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Two arrays + tabulation", twoArraysTabulation(nums), expected[i]);
            check("Recursion", bruteForce(nums), expected[i]);
            check("Memoization", memoization(nums), expected[i]);
            check("Range tabulation", rangeTabulation(nums), expected[i]);
            check("Space-optimized DP", spaceOptimized(nums), expected[i]);
            check("Take and skip DP", takeAndSkip(nums), expected[i]);
        }

        // Maximum-length case: skip exponential recursion.
        int[] large = new int[100];
        Arrays.fill(large, 1000);
        check("Large - two arrays", twoArraysTabulation(large), 50000);
        check("Large - memoization", memoization(large), 50000);
        check("Large - range tabulation", rangeTabulation(large), 50000);
        check("Large - space-optimized", spaceOptimized(large), 50000);
        check("Large - take and skip", takeAndSkip(large), 50000);
        System.out.println("\nAll 71 checks passed.");
    }
}
