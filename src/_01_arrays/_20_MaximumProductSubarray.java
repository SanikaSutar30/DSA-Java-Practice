package _01_arrays;

import java.util.Arrays;

/**
 * LeetCode 152: Maximum Product Subarray.
 * Find the maximum product of a nonempty contiguous subarray.
 */
public class _20_MaximumProductSubarray {

    // Approach 1: Brute force | O(N^3) time, O(1) space.
    public static int bruteForce(int[] nums) {
        int maxProduct = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int product = 1;
                for (int k = i; k <= j; k++) {
                    product *= nums[k];
                }
                maxProduct = Math.max(maxProduct, product);
            }
        }
        return maxProduct;
    }

    // Approach 2: Running product | O(N^2) time, O(1) space.
    public static int runningProduct(int[] nums) {
        int maxProduct = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int product = 1;
            for (int j = i; j < nums.length; j++) {
                product *= nums[j];
                maxProduct = Math.max(maxProduct, product);
            }
        }
        return maxProduct;
    }

    // Approach 3: Prefix and suffix products | O(N) time, O(1) space.
    // A zero splits the array into independent nonzero segments.
    public static int prefixSuffix(int[] nums) {
        int prefix = 1;
        int suffix = 1;
        int maxProduct = Integer.MIN_VALUE;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (prefix == 0) {
                prefix = 1;
            }
            if (suffix == 0) {
                suffix = 1;
            }

            prefix *= nums[i];
            suffix *= nums[n - 1 - i];
            maxProduct = Math.max(maxProduct, Math.max(prefix, suffix));
        }
        return maxProduct;
    }

    // Approach 4: Dynamic programming | O(N) time, O(N) space.
    // Track both the maximum and minimum product ending at each index.
    public static int dynamicProgramming(int[] nums) {
        int n = nums.length;
        int[] maxDP = new int[n];
        int[] minDP = new int[n];
        maxDP[0] = nums[0];
        minDP[0] = nums[0];

        int maxProduct = nums[0];
        for (int i = 1; i < n; i++) {
            int a = nums[i] * maxDP[i - 1];
            int b = nums[i] * minDP[i - 1];
            maxDP[i] = Math.max(nums[i], Math.max(a, b));
            minDP[i] = Math.min(nums[i], Math.min(a, b));
            maxProduct = Math.max(maxProduct, maxDP[i]);
        }
        return maxProduct;
    }

    // Approach 5a: Modified Kadane with temporary values (recommended).
    // O(N) time, O(1) space.
    public static int modifiedKadane(int[] nums) {
        int currentMax = nums[0];
        int currentMin = nums[0];
        int maxProduct = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            // Compute both products before changing either state.
            int a = num * currentMax;
            int b = num * currentMin;
            currentMax = Math.max(num, Math.max(a, b));
            currentMin = Math.min(num, Math.min(a, b));

            maxProduct = Math.max(maxProduct, currentMax);
        }
        return maxProduct;
    }

    // Approach 5b: Modified Kadane using swap | O(N) time, O(1) space.
    public static int modifiedKadaneSwap(int[] nums) {
        int currentMax = nums[0];
        int currentMin = nums[0];
        int maxProduct = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            // Multiplication by a negative reverses the roles of max and min.
            if (num < 0) {
                int temp = currentMax;
                currentMax = currentMin;
                currentMin = temp;
            }

            currentMax = Math.max(num, num * currentMax);
            currentMin = Math.min(num, num * currentMin);
            maxProduct = Math.max(maxProduct, currentMax);
        }
        return maxProduct;
    }

    // Submission-style entry point.
    public static int maxProduct(int[] nums) {
        return modifiedKadane(nums);
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
            {2, 3, -2, 4},
            {-2, 0, -1},
            {-2, 3, -4},
            {2, 0, 3, 4},
            {-2},
            {-1, -2, -3},
            {0, 0, 0},
            {2, 3, 4},
            {2, -3, 4, -5, 6, -2},
            {0, -2, -3, 0, -2},
            {1},
            {-1, 0, -1}
        };
        int[] expected = {6, 0, 24, 12, -2, 6, 0, 24, 720, 6, 1, 0};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));

            check("Brute force", bruteForce(nums), expected[i]);
            check("Running product", runningProduct(nums), expected[i]);
            check("Prefix and suffix", prefixSuffix(nums), expected[i]);
            check("Dynamic programming", dynamicProgramming(nums), expected[i]);
            check("Modified Kadane", modifiedKadane(nums), expected[i]);
            check("Modified Kadane swap", modifiedKadaneSwap(nums), expected[i]);
            check("Optimal entry point", maxProduct(nums), expected[i]);
        }
        System.out.println("\nAll 84 result checks passed.");
    }
}
