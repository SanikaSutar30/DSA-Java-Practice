package _01_arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** LeetCode 268: Missing Number. Exactly one value is missing from [0, n]. */
public class _7_MissingNumber {

    // Approach 1: Brute force | O(n^2) time, O(1) auxiliary space.
    public static int bruteForce(int[] nums) {
        int n = nums.length;

        // Search for each possible number.
        for (int i = 0; i <= n; i++) {
            boolean found = false;
            for (int j = 0; j < n; j++) {
                if (nums[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return i;
            }
        }
        return -1;
    }

    // Approach 2: Sorting | O(n log n) time, space depends on sorting.
    // Modifies the original array.
    public static int sortingApproach(int[] nums) {
        Arrays.sort(nums);

        // Every value should match its index until the missing number.
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i) {
                return i;
            }
        }
        return nums.length;
    }

    // Approach 3: HashSet | O(n) expected time, O(n) auxiliary space.
    public static int hashSetApproach(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        for (int i = 0; i <= nums.length; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }
        return -1;
    }

    // Approach 4: Frequency array | O(n) time, O(n) auxiliary space.
    public static int frequencyArrayApproach(int[] nums) {
        int[] frequency = new int[nums.length + 1];
        for (int num : nums) {
            frequency[num]++;
        }

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] == 0) {
                return i;
            }
        }
        return -1;
    }

    // Approach 5: Mathematical sum | O(n) time, O(1) auxiliary space.
    public static int mathematicalSumApproach(int[] nums) {
        int n = nums.length;

        // Use long to avoid intermediate integer overflow.
        long expectedSum = (long) n * (n + 1L) / 2;
        long actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }

        return (int) (expectedSum - actualSum);
    }

    // Approach 6: XOR | O(n) time, O(1) auxiliary space.
    public static int xorApproach(int[] nums) {
        int n = nums.length;
        int xor = n;

        // XOR all expected and actual values; equal values cancel.
        // n is included above because the loop covers indices 0 to n-1.
        for (int i = 0; i < n; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{3, 0, 1}, {0, 1}, {9, 6, 4, 2, 3, 5, 7, 0, 1},
                {1}, {0}, {2, 1, 3}, {0, 1, 2, 3}};
        int[] expected = {2, 2, 8, 0, 1, 0, 4};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            check("Sorting", sortingApproach(nums.clone()), expected[i]);
            check("HashSet", hashSetApproach(nums), expected[i]);
            check("Frequency array", frequencyArrayApproach(nums), expected[i]);
            check("Mathematical sum", mathematicalSumApproach(nums), expected[i]);
            check("XOR", xorApproach(nums), expected[i]);
        }
        System.out.println("\nAll 42 checks passed.");
    }
}
