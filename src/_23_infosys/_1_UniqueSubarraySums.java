package _23_infosys;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Unique Subarray Sums (previous Infosys practice question, 7 July 2024, as supplied).
 * Count the distinct sums of all non-empty contiguous subarrays.
 *
 * The supplied constraints specify N <= 100000 but omit the value range.
 * These are baseline algorithms: O(n^2) expected time/space may be too
 * expensive at maximum N. No full-constraint optimality is claimed.
 * HashSet.size() returns int; sufficiently large distinct counts would also
 * require an algorithm capable of counting beyond the collection size limit.
 */
public class _1_UniqueSubarraySums {

    // Approach 1: Brute force | O(n^3) expected time, O(n^2) worst-case space.
    public static int bruteForce(int[] nums) {
        Set<Long> sums = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                long sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += nums[k];
                }
                sums.add(sum);
            }
        }
        return sums.size();
    }

    // Approach 2: Running sum | O(n^2) expected time, O(n^2) worst-case space.
    public static int runningSumApproach(int[] nums) {
        Set<Long> sums = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            long sum = 0;
            for (int j = i; j < nums.length; j++) {
                // Extend the current subarray without recalculating its sum.
                sum += nums[j];
                sums.add(sum);
            }
        }
        return sums.size();
    }

    // Approach 3: Prefix sum | O(n^2) expected time, O(n^2) worst-case space.
    public static int prefixSumApproach(int[] nums) {
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Set<Long> sums = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                // Sum of nums[i..j] in constant time.
                sums.add(prefix[j + 1] - prefix[i]);
            }
        }
        return sums.size();
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{7, 2, 3, 2, 2}, {4, 10, 5, 2, 2}, {1, 2, 3},
                {0, 0}, {-1, 1}, {5}, {1, 1, 1}, {Integer.MAX_VALUE, Integer.MAX_VALUE}};
        int[] expected = {9, 12, 5, 1, 3, 1, 3, 2};

        for (int i = 0; i < inputs.length; i++) {
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(inputs[i]));
            check("Brute force", bruteForce(inputs[i]), expected[i]);
            check("Running sum", runningSumApproach(inputs[i]), expected[i]);
            check("Prefix sum", prefixSumApproach(inputs[i]), expected[i]);
        }
        System.out.println("\nAll 24 checks passed.");
    }
}
