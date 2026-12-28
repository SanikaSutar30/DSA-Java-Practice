package _01_arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** LeetCode 41: First Missing Positive. */
public class _22_FirstMissingPositive {

    // Approach 1: Brute force.
    // TC: O(n^2), SC: O(1).
    public static int bruteForce(int[] nums) {
        int n = nums.length;
        for (int i = 1; i <= n; i++) {
            boolean found = false;
            for (int num : nums) {
                if (num == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return i;
            }
        }
        return n + 1;
    }

    // Approach 2: Sorting (modifies input).
    // TC: O(n log n), SC: depends on sorting implementation.
    public static int sortingApproach(int[] nums) {
        Arrays.sort(nums);
        int missing = 1;
        for (int num : nums) {
            if (num == missing) {
                missing++;
            } else if (num > missing) {
                return missing;
            }
        }
        return missing;
    }

    // Approach 3: HashSet.
    // TC: O(n) expected, SC: O(n).
    public static int hashSetApproach(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (num > 0 && num <= n) {
                set.add(num);
            }
        }
        for (int i = 1; i <= n; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }
        return n + 1;
    }

    // Approach 4: Frequency array.
    // TC: O(n), SC: O(n).
    public static int frequencyArrayApproach(int[] nums) {
        int n = nums.length;
        int[] frequency = new int[n + 1];
        for (int num : nums) {
            if (num > 0 && num <= n) {
                frequency[num]++;
            }
        }
        for (int i = 1; i <= n; i++) {
            if (frequency[i] == 0) {
                return i;
            }
        }
        return n + 1;
    }

    // Approach 5: Boolean presence array.
    // TC: O(n), SC: O(n).
    public static int booleanArrayApproach(int[] nums) {
        int n = nums.length;
        boolean[] present = new boolean[n + 1];
        for (int num : nums) {
            if (num > 0 && num <= n) {
                present[num] = true;
            }
        }
        for (int i = 1; i <= n; i++) {
            if (!present[i]) {
                return i;
            }
        }
        return n + 1;
    }

    // Approach 6: Negative marking (modifies input).
    // TC: O(n), SC: O(1).
    public static int negativeMarkingApproach(int[] nums) {
        int n = nums.length;

        // Replace invalid values before calling Math.abs.
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }

        // Mark the index corresponding to each valid number.
        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);
            if (num <= n) {
                int index = num - 1;
                if (nums[index] > 0) {
                    nums[index] = -nums[index];
                }
            }
        }

        // The first positive index represents the missing number.
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        return n + 1;
    }

    // Approach 7: Cyclic sort (optimal; modifies input).
    // TC: O(n), SC: O(1).
    public static int optimalApproach(int[] nums) {
        int n = nums.length;
        int i = 0;

        // Place valid elements at index value - 1.
        while (i < n) {
            int num = nums[i];
            // Validate range before computing or accessing the target index.
            if (num > 0 && num <= n && nums[num - 1] != num) {
                swap(nums, i, num - 1);
            } else {
                i++;
            }
        }

        // Find the first position with an incorrect value.
        for (i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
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
                {1, 2, 0}, {3, 4, -1, 1}, {7, 8, 9, 11, 12},
                {1, 2, 3, 4}, {-1, -2, 0}, {1, 1, 2, 2, 3},
                {1}, {2}, {1, 1}, {2, 2}, {2, 1},
                {Integer.MIN_VALUE, Integer.MAX_VALUE, 1}
        };
        int[] expected = {3, 2, 1, 5, 1, 4, 2, 1, 2, 1, 3, 2};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            check("Sorting", sortingApproach(nums.clone()), expected[i]);
            check("HashSet", hashSetApproach(nums), expected[i]);
            check("Frequency array", frequencyArrayApproach(nums), expected[i]);
            check("Boolean array", booleanArrayApproach(nums), expected[i]);
            check("Negative marking", negativeMarkingApproach(nums.clone()), expected[i]);
            check("Cyclic sort", optimalApproach(nums.clone()), expected[i]);
        }
        System.out.println("\nAll 84 checks passed.");
    }
}
