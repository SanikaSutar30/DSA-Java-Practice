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

    // Approach 3: Kadane's algorithm | O(n) time, O(1) space.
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

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{-2, 1, -3, 4, -1, 2, 1, -5, 4}, {1},
                {5, 4, -1, 7, 8}, {-8, -2, -5}, {0}, {2, 3}};
        int[] expected = {6, 1, 23, -2, 0, 5};

        for (int i = 0; i < inputs.length; i++) {
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(inputs[i]));
            check("Brute force", bruteForce(inputs[i]), expected[i]);
            check("Running sum", runningSumApproach(inputs[i]), expected[i]);
            check("Kadane", optimalApproach(inputs[i]), expected[i]);
        }
        System.out.println("\nAll 18 checks passed.");
    }
}
