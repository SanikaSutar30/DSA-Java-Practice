package _01_arrays;

import java.util.Arrays;

/** LeetCode 53: Maximum Subarray. Find the largest sum of a non-empty contiguous subarray. */
public class _4_MaximumSubarray {

    // Approach 1: Brute force | O(n^3) time, O(1) space.
    public static int bruteForce(int[] nums) {
        int maxSum = nums[0];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += nums[k];
                }
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }

    // Approach 2: Running sum | O(n^2) time, O(1) space.
    public static int runningSumApproach(int[] nums) {
        int maxSum = nums[0];
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }

    // Approach 3: Prefix sum array | O(n^2) time, O(n) space.
    public static int prefixSumApproach(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        int maxSum = nums[0];
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                maxSum = Math.max(maxSum, prefix[j + 1] - prefix[i]);
            }
        }
        return maxSum;
    }

    // Approach 4: Prefix sum + minimum prefix | O(n) time, O(1) space.
    public static int minimumPrefixApproach(int[] nums) {
        int prefixSum = 0;
        int minPrefix = 0;
        int maxSum = nums[0];
        for (int num : nums) {
            prefixSum += num;
            // Update maximum before minimum to exclude empty subarrays.
            maxSum = Math.max(maxSum, prefixSum - minPrefix);
            minPrefix = Math.min(minPrefix, prefixSum);
        }
        return maxSum;
    }

    // Approach 5: Divide and conquer | O(n log n) time, O(log n) stack space.
    public static int divideAndConquer(int[] nums) {
        return divide(nums, 0, nums.length - 1);
    }

    private static int divide(int[] nums, int low, int high) {
        if (low == high) {
            return nums[low];
        }
        int mid = low + (high - low) / 2;
        int leftMax = divide(nums, low, mid);
        int rightMax = divide(nums, mid + 1, high);

        int sum = 0;
        int leftSuffix = Integer.MIN_VALUE;
        for (int i = mid; i >= low; i--) {
            sum += nums[i];
            leftSuffix = Math.max(leftSuffix, sum);
        }

        sum = 0;
        int rightPrefix = Integer.MIN_VALUE;
        for (int i = mid + 1; i <= high; i++) {
            sum += nums[i];
            rightPrefix = Math.max(rightPrefix, sum);
        }

        int crossing = leftSuffix + rightPrefix;
        return Math.max(crossing, Math.max(leftMax, rightMax));
    }

    // Approach 6: Dynamic programming | O(n) time, O(n) space.
    public static int dynamicProgramming(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        int maxSum = dp[0];
        for (int i = 1; i < nums.length; i++) {
            // dp[i] is the best nonempty subarray sum ending at index i.
            dp[i] = Math.max(nums[i], nums[i] + dp[i - 1]);
            maxSum = Math.max(maxSum, dp[i]);
        }
        return maxSum;
    }

    // Approach 7a: Kadane's algorithm | O(n) time, O(1) space.
    public static int optimalApproach(int[] nums) {
        int maxSum = nums[0];
        int currentMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Either start a new subarray or extend the previous one.
            currentMax = Math.max(nums[i], nums[i] + currentMax);
            maxSum = Math.max(currentMax, maxSum);
        }
        return maxSum;
    }

    // Approach 7b: Kadane with negative-sum reset | O(n) time, O(1) space.
    public static int kadaneReset(int[] nums) {
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int num : nums) {
            sum += num;
            // Update the maximum before resetting, including all-negative arrays.
            maxSum = Math.max(maxSum, sum);
            if (sum < 0) {
                sum = 0;
            }
        }
        return maxSum;
    }

    // Approach 7c: Kadane with indices | O(n) time, O(1) extra space.
    // Return one optimal nonempty subarray, using inclusive indices.
    public record SubarrayResult(int sum, int start, int end) {}

    public static SubarrayResult kadaneWithIndices(int[] nums) {
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        int start = 0;
        int ansStart = 0;
        int ansEnd = 0;
        for (int i = 0; i < nums.length; i++) {
            if (sum == 0) {
                start = i;
            }
            sum += nums[i];
            if (sum > maxSum) {
                maxSum = sum;
                ansStart = start;
                ansEnd = i;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return new SubarrayResult(maxSum, ansStart, ansEnd);
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{-2, 1, -3, 4, -1, 2, 1, -5, 4}, {1},
                {5, 4, -1, 7, 8}, {-8, -2, -5}, {0}, {2, 3}, {0, 0, 0}, {-5}, {2, -1, 3}, {-3, 0, -2}};
        int[] expected = {6, 1, 23, -2, 0, 5, 0, -5, 4, 0};

        for (int i = 0; i < inputs.length; i++) {
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(inputs[i]));
            check("Brute force", bruteForce(inputs[i]), expected[i]);
            check("Running sum", runningSumApproach(inputs[i]), expected[i]);
            check("Prefix sum array", prefixSumApproach(inputs[i]), expected[i]);
            check("Minimum prefix", minimumPrefixApproach(inputs[i]), expected[i]);
            check("Divide and conquer", divideAndConquer(inputs[i]), expected[i]);
            check("Dynamic programming", dynamicProgramming(inputs[i]), expected[i]);
            check("Kadane Math.max", optimalApproach(inputs[i]), expected[i]);
            check("Kadane reset", kadaneReset(inputs[i]), expected[i]);

            SubarrayResult result = kadaneWithIndices(inputs[i]);
            check("Kadane with indices", result.sum(), expected[i]);
            if (result.start() < 0 || result.start() > result.end()
                    || result.end() >= inputs[i].length) {
                throw new AssertionError("Invalid subarray bounds");
            }
            int actualSum = 0;
            for (int j = result.start(); j <= result.end(); j++) {
                actualSum += inputs[i][j];
            }
            check("Verified subarray sum", actualSum, expected[i]);
            System.out.println("Subarray: " + Arrays.toString(
                    Arrays.copyOfRange(inputs[i], result.start(), result.end() + 1)));
        }
        System.out.println("\nAll 100 checks passed.");
    }
}
