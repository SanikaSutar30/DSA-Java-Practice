package _17_dynamicprogramming;

import java.util.Arrays;

/** LeetCode 198: House Robber. Maximum sum of non-adjacent elements. */
public class _3_HouseRobber {

    // Approach 1: Brute force recursion (small inputs only).
    // TC: O(2^n) upper bound, SC: O(n) recursion stack.
    public static int bruteForce(int[] nums) {
        return recurse(nums, nums.length - 1);
    }

    private static int recurse(int[] nums, int i) {
        if (i < 0) {
            return 0;
        }

        // Pick the current element or skip it.
        int pick = nums[i] + recurse(nums, i - 2);
        int notPick = recurse(nums, i - 1);
        return Math.max(pick, notPick);
    }

    // Approach 2: Recursion + memoization (top-down DP).
    // TC: O(n), SC: O(n) DP array and recursion stack.
    public static int memoization(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return solve(nums, nums.length - 1, dp);
    }

    private static int solve(int[] nums, int i, int[] dp) {
        if (i < 0) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int pick = nums[i] + solve(nums, i - 2, dp);
        int notPick = solve(nums, i - 1, dp);
        dp[i] = Math.max(pick, notPick);
        return dp[i];
    }

    // Approach 3: Tabulation (bottom-up DP).
    // TC: O(n), SC: O(n).
    public static int tabulation(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return nums[0];
        }

        // dp[i] is the maximum non-adjacent sum through index i.
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            int pick = nums[i] + dp[i - 2];
            int notPick = dp[i - 1];
            dp[i] = Math.max(pick, notPick);
        }
        return dp[n - 1];
    }

    // Approach 4: Space-optimized DP (recommended; preserves input).
    // TC: O(n), SC: O(1).
    public static int spaceOptimized(int[] nums) {
        int prev2 = 0;
        int prev1 = 0;

        for (int num : nums) {
            int current = Math.max(num + prev2, prev1);

            // Shift the two previous DP values.
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    // Approach 5: Take and skip (two-state DP).
    // TC: O(n), SC: O(1).
    public static int takeAndSkip(int[] nums) {
        int take = 0;
        int skip = 0;

        for (int num : nums) {
            // Taking current requires skipping previous.
            int newTake = skip + num;
            // Skipping current allows either previous state.
            int newSkip = Math.max(take, skip);

            take = newTake;
            skip = newSkip;
        }
        return Math.max(take, skip);
    }

    // Approach 6: In-place DP (modifies original input).
    // TC: O(n), SC: O(1) auxiliary space.
    public static int inPlaceDP(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return nums[0];
        }

        nums[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            int pick = nums[i] + nums[i - 2];
            int notPick = nums[i - 1];
            nums[i] = Math.max(pick, notPick);
        }
        return nums[n - 1];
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
                {1, 2, 3, 1}, {2, 7, 9, 3, 1}, {2, 7, 3, 1, 4, 2, 1, 8},
                {6, 9, 6}, {5}, {2, 1}, {0, 0, 0}, {2, 1, 1, 2},
                {400, 400}, {0}, {}
        };
        int[] expected = {4, 12, 19, 12, 5, 2, 0, 4, 400, 0, 0};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            check("Memoization", memoization(nums), expected[i]);
            check("Tabulation", tabulation(nums), expected[i]);
            check("Space-optimized DP", spaceOptimized(nums), expected[i]);
            check("Take and skip", takeAndSkip(nums), expected[i]);
            check("In-place DP", inPlaceDP(nums.clone()), expected[i]);
        }

        // Test the maximum input length without exponential recursion.
        int[] large = new int[100];
        Arrays.fill(large, 400);
        check("Large input - Memoization", memoization(large), 20000);
        check("Large input - Tabulation", tabulation(large), 20000);
        check("Large input - Space-optimized DP", spaceOptimized(large), 20000);
        check("Large input - Take and skip", takeAndSkip(large), 20000);
        check("Large input - In-place DP", inPlaceDP(large.clone()), 20000);

        System.out.println("\nAll 71 checks passed.");
    }
}
