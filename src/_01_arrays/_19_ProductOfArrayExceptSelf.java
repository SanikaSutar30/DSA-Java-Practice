package _01_arrays;

import java.util.Arrays;

/**
 * LeetCode 238: Product of Array Except Self.
 * Required O(N) time without division; output array is excluded from auxiliary space.
 */
public class _19_ProductOfArrayExceptSelf {

    // Approach 1: Brute force | O(N^2) time, O(1) auxiliary space.
    public static int[] bruteForce(int[] nums) {
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int product = 1;
            for (int j = 0; j < nums.length; j++) {
                if (i != j) {
                    product *= nums[j];
                }
            }
            answer[i] = product;
        }
        return answer;
    }

    // Approach 2: Division with zero handling | O(N) time, O(1) auxiliary space.
    // Included for practice only: division violates the problem requirement.
    public static int[] divisionApproach(int[] nums) {
        int[] answer = new int[nums.length];
        int zeroCount = 0;

        for (int num : nums) {
            if (num == 0) {
                zeroCount++;
            }
        }
        if (zeroCount > 1) {
            return answer;
        }

        // Long protects the total product when it exceeds the int range.
        long product = 1;
        for (int num : nums) {
            if (num != 0) {
                product *= num;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (zeroCount == 1) {
                answer[i] = nums[i] == 0 ? (int) product : 0;
            } else {
                answer[i] = (int) (product / nums[i]);
            }
        }
        return answer;
    }

    // Approach 3: Prefix and suffix product arrays | O(N) time, O(N) auxiliary space.
    public static int[] prefixSuffixArrays(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] answer = new int[n];

        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }

        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            answer[i] = prefix[i] * suffix[i];
        }
        return answer;
    }

    // Approach 4: Prefix array + running suffix | O(N) time, O(N) auxiliary space.
    public static int[] prefixArrayRunningSuffix(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] answer = new int[n];

        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            // Use suffix before including the current element.
            answer[i] = prefix[i] * suffix;
            suffix *= nums[i];
        }
        return answer;
    }

    // Approach 5a: Space-optimized prefix and suffix (recommended).
    // O(N) time, O(1) auxiliary space excluding the output array.
    public static int[] optimizedApproach(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        int prefix = 1;
        for (int i = 0; i < n; i++) {
            // Store left product directly in the result.
            answer[i] = prefix;
            prefix *= nums[i];
        }

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            // Multiply left product by right product, excluding nums[i].
            answer[i] *= suffix;
            suffix *= nums[i];
        }
        return answer;
    }

    // Approach 5b: Simultaneous left and right traversal.
    // O(N) time, O(1) auxiliary space excluding the result.
    public static int[] optimizedBothDirections(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        Arrays.fill(answer, 1);

        int prefix = 1;
        int suffix = 1;
        for (int i = 0; i < n; i++) {
            int j = n - 1 - i;
            answer[i] *= prefix;
            prefix *= nums[i];

            answer[j] *= suffix;
            suffix *= nums[j];
        }
        return answer;
    }

    // Submission-style entry point.
    public static int[] productExceptSelf(int[] nums) {
        return optimizedApproach(nums);
    }

    private static void check(String approach, int[] actual, int[] expected) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(approach + ": expected " + Arrays.toString(expected)
                    + ", got " + Arrays.toString(actual));
        }
        System.out.println(approach + ": " + Arrays.toString(actual) + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
            {1, 2, 3, 4},
            {-1, 1, 0, -3, 3},
            {0, 0, 3, 4},
            {2, 3},
            {-1, -2, -3},
            {1, 1, 1, 1},
            {0, 5},
            {0, 0},
            {0, -2, 3, -4},
            {2, -3, 4, -5}
        };

        int[][] expected = {
            {24, 12, 8, 6},
            {0, 0, 9, 0, 0},
            {0, 0, 0, 0},
            {3, 2},
            {6, 3, 2},
            {1, 1, 1, 1},
            {5, 0},
            {0, 0},
            {24, 0, 0, 0},
            {60, -40, 30, -24}
        };

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            check("Division", divisionApproach(nums), expected[i]);
            check("Prefix and suffix arrays", prefixSuffixArrays(nums), expected[i]);
            check("Prefix array + running suffix", prefixArrayRunningSuffix(nums), expected[i]);
            check("Optimized two-pass", optimizedApproach(nums), expected[i]);
            check("Optimized both directions", optimizedBothDirections(nums), expected[i]);
            check("Optimal entry point", productExceptSelf(nums), expected[i]);
        }
        System.out.println("\nAll 70 result checks passed.");
    }
}
