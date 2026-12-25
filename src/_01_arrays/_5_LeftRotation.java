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

    // Approach 2: Temporary array | O(n) time, O(d) auxiliary space.
    public static void temporaryArrayApproach(int[] nums, int d) {
        int n = nums.length;
        if (n == 0) {
            return;
        }
        d %= n;

        // Save the first d elements.
        int[] temp = new int[d];
        for (int i = 0; i < d; i++) {
            temp[i] = nums[i];
        }

        // Shift the remaining elements left.
        for (int i = d; i < n; i++) {
            nums[i - d] = nums[i];
        }

        // Copy saved elements to the end.
        for (int i = 0; i < d; i++) {
            nums[n - d + i] = temp[i];
        }
    }

    // Approach 3: Modular indexing | O(n) time, O(n) auxiliary space.
    public static void modularIndexingApproach(int[] nums, int d) {
        int n = nums.length;
        if (n == 0) {
            return;
        }
        d %= n;
        int[] temp = new int[n];

        // Read the element d positions ahead, wrapping around.
        for (int i = 0; i < n; i++) {
            temp[i] = nums[(int) (((long) i + d) % n)];
        }

        // Copy the rotated array back.
        for (int i = 0; i < n; i++) {
            nums[i] = temp[i];
        }
    }

    // Approach 4: Reversal algorithm | O(n) time, O(1) auxiliary space.
    public static void optimalApproach(int[] nums, int d) {
        int n = nums.length;
        if (n == 0) {
            return;
        }
        d %= n;

        // Reverse first d elements.
        reverse(nums, 0, d - 1);

        // Reverse remaining n-d elements.
        reverse(nums, d, n - 1);

        // Reverse the entire array.
        reverse(nums, 0, n - 1);
    }

    public static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    private static void check(String approach, int[] actual, int[] expected) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(approach + ": expected "
                    + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
        System.out.println(approach + ": " + Arrays.toString(actual) + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{1, 2, 3, 4, 5}, {1, 2, 3, 4, 5},
                {1, 2, 3}, {7}, {}, {1, 2, 3}};
        int[] rotations = {2, 7, 0, 5, 3, 3};
        int[][] expected = {{3, 4, 5, 1, 2}, {3, 4, 5, 1, 2},
                {1, 2, 3}, {7}, {}, {1, 2, 3}};

        for (int i = 0; i < inputs.length; i++) {
            int d = rotations[i];
            int[] brute = inputs[i].clone();
            int[] temporary = inputs[i].clone();
            int[] modular = inputs[i].clone();
            int[] optimal = inputs[i].clone();

            System.out.println("\nTest " + (i + 1) + ": "
                    + Arrays.toString(inputs[i]) + ", d = " + d);

            leftRotate(brute, d);
            check("Brute force", brute, expected[i]);

            temporaryArrayApproach(temporary, d);
            check("Temporary array", temporary, expected[i]);

            modularIndexingApproach(modular, d);
            check("Modular indexing", modular, expected[i]);

            optimalApproach(optimal, d);
            check("Reversal algorithm", optimal, expected[i]);
        }
        System.out.println("\nAll 24 checks passed.");
    }
}
