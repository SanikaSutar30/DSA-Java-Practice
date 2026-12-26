package _01_arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Count index pairs (i, j), i < j, whose elements sum to target.
 * Duplicate values at different indices count as separate pairs.
 */
public class _9_CountPairsWithGivenSum {

    // Approach 1: Brute force
    // Time Complexity: O(N^2)
    // Auxiliary Space Complexity: O(1)
    public static long bruteForce(int[] arr, int target) {
        long count = 0;

        // Check every possible pair.
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                // Use long to avoid integer overflow during addition.
                if ((long) arr[i] + arr[j] == target) {
                    count++;
                }
            }
        }

        return count;
    }

    // Approach 2: Sorting + Binary Search
    // Time Complexity: O(N log N)
    // Auxiliary Space Complexity: O(1) excluding the sorting algorithm's
    // auxiliary space, which depends on the sorting implementation.
    // This approach modifies the original array.
    public static long sortingBinarySearchApproach(int[] arr, int target) {
        Arrays.sort(arr);
        long count = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            long complement = (long) target - arr[i];

            // Search only after i to avoid counting the same pair twice.
            // Find the first matching position and the position after
            // the last match, so duplicate complements are all counted.
            int first = lowerBound(arr, i + 1, n, complement);
            int last = upperBound(arr, i + 1, n, complement);

            count += last - first;
        }

        return count;
    }

    // First index with a value >= target in the half-open range [low, high).
    private static int lowerBound(int[] arr, int low, int high, long target) {
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // First index with a value > target in the half-open range [low, high).
    private static int upperBound(int[] arr, int low, int high, long target) {
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // Approach 3: One-pass HashMap (Optimal)
    // Time Complexity: O(N) expected (average case)
    // Auxiliary Space Complexity: O(N)
    public static long hashMapApproach(int[] arr, int target) {
        Map<Long, Integer> map = new HashMap<>();
        long count = 0;

        for (int num : arr) {
            // Calculate the complement without integer overflow.
            long complement = (long) target - num;

            // Count all previously visited matching elements.
            count += map.getOrDefault(complement, 0);

            // Store the current element after checking its complement,
            // ensuring that an element is never paired with itself.
            map.put((long) num, map.getOrDefault((long) num, 0) + 1);
        }

        return count;
    }

    private static void check(String approach, long actual, long expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {1, 5, 7, -1, 5},
                {1, 1, 1, 1},
                {1, 2, 3, 4, 5},
                {1, 2, 3},
                {0, 0, 0},
                {-3, -2, 1, 2, 3},
                {},
                {5},
                {Integer.MAX_VALUE, Integer.MAX_VALUE, -1, Integer.MIN_VALUE}
        };
        int[] targets = {6, 2, 5, 10, 0, 0, 0, 10, -2};
        long[] expected = {3, 6, 2, 0, 3, 2, 0, 0, 0};

        for (int i = 0; i < inputs.length; i++) {
            int[] arr = inputs[i];
            int target = targets[i];

            System.out.println("\nTest " + (i + 1) + ": "
                    + Arrays.toString(arr) + ", target = " + target);

            check("Brute force", bruteForce(arr, target), expected[i]);
            check("Sorting + Binary Search",
                    sortingBinarySearchApproach(arr.clone(), target), expected[i]);
            check("HashMap", hashMapApproach(arr, target), expected[i]);
        }

        System.out.println("\nAll 27 checks passed.");
    }
}
