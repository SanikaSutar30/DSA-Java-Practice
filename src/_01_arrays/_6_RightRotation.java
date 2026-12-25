package _01_arrays;

import java.util.Arrays;

/** LeetCode 189: Rotate Array (right rotation by k positions, k >= 0). */
public class _6_RightRotation {

    // Method 1: Reverse parts first | O(n) time, O(1) auxiliary space.
    public static void reversalPartsFirst(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) {
            return;
        }
        k %= n;

        // Reverse the first n-k elements.
        reverse(nums, 0, n - k - 1);

        // Reverse the last k elements.
        reverse(nums, n - k, n - 1);

        // Reverse the entire array.
        reverse(nums, 0, n - 1);
    }

    // Method 2: Reverse entire array first | O(n) time, O(1) auxiliary space.
    public static void reversalWholeFirst(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) {
            return;
        }
        k %= n;

        // Reverse the entire array.
        reverse(nums, 0, n - 1);

        // Reverse the first k elements.
        reverse(nums, 0, k - 1);

        // Reverse the remaining n-k elements.
        reverse(nums, k, n - 1);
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

    private static void check(String method, int[] actual, int[] expected) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(method + ": expected "
                    + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
        System.out.println(method + ": " + Arrays.toString(actual) + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{1, 2, 3, 4, 5, 6, 7}, {-1, -100, 3, 99},
                {1, 2, 3, 4, 5}, {1, 2, 3}, {7}, {}, {1, 2, 3}};
        int[] rotations = {3, 2, 7, 0, 5, 3, 3};
        int[][] expected = {{5, 6, 7, 1, 2, 3, 4}, {3, 99, -1, -100},
                {4, 5, 1, 2, 3}, {1, 2, 3}, {7}, {}, {1, 2, 3}};

        for (int i = 0; i < inputs.length; i++) {
            int k = rotations[i];
            int[] partsFirst = inputs[i].clone();
            int[] wholeFirst = inputs[i].clone();

            System.out.println("\nTest " + (i + 1) + ": "
                    + Arrays.toString(inputs[i]) + ", k = " + k);

            reversalPartsFirst(partsFirst, k);
            check("Reversal: parts first", partsFirst, expected[i]);

            reversalWholeFirst(wholeFirst, k);
            check("Reversal: whole first", wholeFirst, expected[i]);
        }
        System.out.println("\nAll 14 checks passed.");
    }
}
