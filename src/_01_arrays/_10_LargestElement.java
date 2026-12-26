package _01_arrays;

import java.util.Arrays;

/**
 * Infosys SP/DSE mock practice Q1 (Easy).
 * Find the largest element in a nonempty integer array without sorting
 * or using a built-in maximum function.
 * Constraints: 1 <= N <= 100000, -10^9 <= arr[i] <= 10^9.
 * Example: [3, 7, 2, 9, 4] -> 9.
 */
public class _10_LargestElement {

    // Approach 1: Sorting (comparison only; violates the problem restriction).
    // Time: O(N log N). Space: sorting overhead. Modifies input.
    public static int sortingApproach(int[] arr) {
        Arrays.sort(arr);
        return arr[arr.length - 1];
    }

    // Approach 2: Linear traversal (recommended).
    // Time: O(N). Auxiliary space: O(1).
    public static int largest(int[] arr) {
        int max = arr[0]; // Handles arrays containing only negative values.
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // Approach 3: Recursion. n is the number of elements to consider.
    // Time: O(N). Auxiliary space: O(N) call stack.
    // Not suitable for very large arrays due to StackOverflowError.
    public static int recursiveApproach(int[] arr, int n) {
        if (n == 1) {
            return arr[0];
        }
        int max = recursiveApproach(arr, n - 1);
        return arr[n - 1] > max ? arr[n - 1] : max;
    }

    // Follow-up: Array already sorted in ascending/descending order.
    // Duplicates do not affect the answer. Time: O(1). Space: O(1).
    public static int sortedAscending(int[] arr) {
        return arr[arr.length - 1];
    }

    public static int sortedDescending(int[] arr) {
        return arr[0];
    }

    private static void check(int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        int[][] inputs = {{3, 7, 2, 9, 4}, {-8, -3, -10, -1}, {5},
                {4, 4, 4}, {1, 2, 3, 4}, {5, 4, 3, 2}, {0, 0}, {-5, 0, 8, -2}};
        int[] expected = {9, -1, 5, 4, 4, 5, 0, 8};
        for (int i = 0; i < inputs.length; i++) {
            check(largest(inputs[i]), expected[i]);
            check(sortingApproach(inputs[i].clone()), expected[i]);
            check(recursiveApproach(inputs[i], inputs[i].length), expected[i]);
        }
        check(sortedAscending(new int[]{1, 2, 3, 5, 5, 9, 9}), 9);
        check(sortedDescending(new int[]{9, 9, 7, 5, 2}), 9);
        System.out.println("All 26 checks passed.");
    }
}
