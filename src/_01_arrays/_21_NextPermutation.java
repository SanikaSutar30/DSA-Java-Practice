package _01_arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** LeetCode 31: Next Permutation. */
public class _21_NextPermutation {

    // Approach 1: Generate all permutations and sort (small inputs only).
    // TC: O(n * n! * log(n!)), SC: O(n * n!).
    public static void bruteForce(int[] nums) {
        List<int[]> permutations = new ArrayList<>();
        generate(nums.clone(), 0, permutations);

        // Sort all permutations lexicographically.
        permutations.sort(_21_NextPermutation::compare);

        // Find the first strictly greater permutation, skipping duplicates.
        for (int[] permutation : permutations) {
            if (compare(permutation, nums) > 0) {
                System.arraycopy(permutation, 0, nums, 0, nums.length);
                return;
            }
        }

        // If no greater permutation exists, use the smallest.
        System.arraycopy(permutations.get(0), 0, nums, 0, nums.length);
    }

    private static void generate(int[] nums, int index, List<int[]> result) {
        if (index == nums.length) {
            result.add(nums.clone());
            return;
        }

        for (int j = index; j < nums.length; j++) {
            swap(nums, index, j);
            generate(nums, index + 1, result);
            swap(nums, index, j); // Backtrack.
        }
    }

    private static int compare(int[] a, int[] b) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return Integer.compare(a[i], b[i]);
            }
        }
        return 0;
    }

    // Approach 2: Find pivot, swap, and sort the suffix.
    // TC: O(n log n) typical sorting bound; SC: depends on the sorting implementation.
    public static void sortingApproach(int[] nums) {
        int i = nums.length - 2;

        // Find the rightmost ascending pair.
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        if (i >= 0) {
            int j = nums.length - 1;

            // Find the smallest element strictly greater than the pivot.
            while (nums[j] <= nums[i]) {
                j--;
            }

            swap(nums, i, j);
        }

        // Sort the suffix (or the entire array when no pivot exists).
        Arrays.sort(nums, i + 1, nums.length);
    }

    // Approach 3: Find pivot, swap, and reverse the suffix (optimal).
    // TC: O(n), SC: O(1).
    public static void optimalApproach(int[] nums) {
        int i = nums.length - 2;

        // Step 1: Find the pivot.
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        if (i >= 0) {
            int j = nums.length - 1;

            // Step 2: Find the rightmost element greater than the pivot.
            while (nums[j] <= nums[i]) {
                j--;
            }

            // Step 3: Swap the pivot and successor.
            swap(nums, i, j);
        }

        // Step 4: Reverse the non-increasing suffix.
        reverse(nums, i + 1, nums.length - 1);
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }

    private static void check(String approach, int[] actual, int[] expected) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(approach + ": expected " +
                    Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
        System.out.println(approach + ": " + Arrays.toString(actual) + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {1, 2, 3}, {3, 2, 1}, {1, 1, 5}, {1}, {2, 2, 2},
                {1, 3, 2}, {2, 1, 5, 4, 3, 0, 0}, {1, 5, 1}, {2, 1}
        };
        int[][] expected = {
                {1, 3, 2}, {1, 2, 3}, {1, 5, 1}, {1}, {2, 2, 2},
                {2, 1, 3}, {2, 3, 0, 0, 1, 4, 5}, {5, 1, 1}, {1, 2}
        };

        for (int i = 0; i < inputs.length; i++) {
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(inputs[i]));

            int[] a = inputs[i].clone();
            bruteForce(a);
            check("Brute force", a, expected[i]);

            int[] b = inputs[i].clone();
            sortingApproach(b);
            check("Pivot + swap + sort", b, expected[i]);

            int[] c = inputs[i].clone();
            optimalApproach(c);
            check("Pivot + swap + reverse", c, expected[i]);
        }

        System.out.println("\nAll 27 checks passed.");
    }
}
