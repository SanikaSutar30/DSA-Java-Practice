package _23_infosys;

import java.util.Arrays;

/**
 * Infosys Practice Question 1 — Count Unique Subarray Sums
 *
 * Given an integer array nums of size N, return the number of
 * distinct sums of all non-empty contiguous subarrays.
 * Count each sum only once, even if multiple subarrays produce it.
 *
 * Example:
 * Input:  nums = [7, 2, 3, 2, 2]
 * Output: 9
 *
 * A subarray must contain consecutive elements.
 * Original supplied constraint: N <= 100000; value range unspecified.
 * These test cases are for independent practice, not full constraint validation.
 */
public class _1_UniqueSubarraySums_Practice {

    public static int countUniqueSubarraySums(int[] nums) {
        // TODO: Write your solution here.

        return -1; // Placeholder: replace with your answer.
    }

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
