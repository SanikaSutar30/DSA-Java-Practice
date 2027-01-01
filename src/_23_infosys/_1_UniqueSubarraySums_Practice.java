package _23_infosys;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Infosys Practice Question 1 — Count Unique Subarray Sums
 *
 * Given an integer array nums of size N, return the number of
 * distinct sums of all non-empty contiguous subarrays.
 * Count each sum only once, even if multiple subarrays produce it.
 *
 * Example:1
 * Input: nums = [7, 2, 3, 2, 2]
 * Output: 9
 * 
 * Example:2
 * Input:
 * N = 3
 * A = [1, 2, 1]
 * Output:
 * 4
 * Distinct subarray sums: 1, 2, 3, 4.
 * 
 * A subarray must contain consecutive elements.
 * Original supplied constraint: N <= 100000; value range unspecified.
 * These test cases are for independent practice, not full constraint
 * validation.
 */
public class _1_UniqueSubarraySums_Practice {

    public static int countUniqueSubarraySums(int[] nums) {
        // Approach — Running Sum + HashSet

        // Store unique subarray sums
        Set<Long> uniqueSums = new HashSet<>();

        // Traverse each starting index
        for (int i = 0; i < nums.length; i++) {

            // Initialize running sum
            long sum = 0;

            // Traverse each ending index
            for (int j = i; j < nums.length; j++) {

                // Calculate running subarray sum
                sum += nums[j];

                // Store unique sum
                uniqueSums.add(sum);
            }
        }

        // Return number of distinct sums
        return uniqueSums.size();
    }

    // - Time Complexity: O(N²) average
    // - Auxiliary Space Complexity: O(N²) worst case

    public static void main(String[] args) {
        int[][] inputs = {
            {7, 2, 3, 2, 2},
            {1, 2, 1},
            {1, 1, 1, 1},
            {1, 2, 3},
            {0, 0},
            {-1, 1},
            {5},
            {Integer.MAX_VALUE, Integer.MAX_VALUE}
        };

        int[] expected = {9, 4, 4, 5, 1, 3, 1, 2};
        int passed = 0;

        for (int i = 0; i < inputs.length; i++) {
            int actual = countUniqueSubarraySums(inputs[i].clone());
            boolean correct = actual == expected[i];

            System.out.println("Test " + (i + 1));
            System.out.println("Input: " + Arrays.toString(inputs[i]));
            System.out.println("Expected: " + expected[i]);
            System.out.println("Actual: " + actual);
            System.out.println(correct ? "PASS" : "FAIL");
            System.out.println();

            if (correct) passed++;
        }

        System.out.println("Passed: " + passed + "/" + inputs.length);
    }
}
