package _01_arrays;

import java.util.Arrays;

/** Left rotation of an array by d positions, where d >= 0. */
public class _5_LeftRotation {

    // Approach 1: Brute force | O(n * d) time, O(1) auxiliary space.
    // Here d is the effective rotation count after taking d % n.
    public static void leftRotate(int[] nums, int d) {
        int n = nums.length;

        if (n == 0) {
            return;
        }

        // Handle rotations greater than the array length.
        d = d % n;

        for (int i = 0; i < d; i++) {
            // Save the first element.
            int temp = nums[0];

            // Shift all remaining elements one position to the left.
            for (int j = 0; j < n - 1; j++) {
                nums[j] = nums[j + 1];
            }

            // Place the saved element at the end.
            nums[n - 1] = temp;
        }
    }

    public static void main(String[] args) {
        int[][] inputs = {{1, 2, 3, 4, 5}, {1, 2, 3, 4, 5},
                {1, 2, 3}, {7}, {}, {1, 2, 3}};
        int[] rotations = {2, 7, 0, 5, 3, 3};
        int[][] expected = {{3, 4, 5, 1, 2}, {3, 4, 5, 1, 2},
                {1, 2, 3}, {7}, {}, {1, 2, 3}};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i].clone();
            leftRotate(nums, rotations[i]);

            if (!Arrays.equals(nums, expected[i])) {
                throw new AssertionError("Test " + (i + 1) + ": expected "
                        + Arrays.toString(expected[i]) + ", got " + Arrays.toString(nums));
            }
            System.out.println("Test " + (i + 1) + ": " + Arrays.toString(nums) + " PASS");
        }
        System.out.println("All 6 checks passed.");
    }
}
