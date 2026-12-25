package _06_prefixsum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** LeetCode 560: Count non-empty contiguous subarrays whose sum equals k. */
public class _1_SubarraySumEqualsK {

    // Approach 1: Brute force | O(n^3) time, O(1) space.
    public static int bruteForce(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int sum = 0;
                for (int m = i; m <= j; m++) {
                    sum += nums[m];
                }
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }

    // Approach 2: Running sum | O(n^2) time, O(1) space.
    public static int runningSumApproach(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }

    private static int[] buildPrefix(int[] nums) {
        int[] prefix = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        return prefix;
    }

    // Approach 3: Prefix sum array | O(n^2) time, O(n) space.
    public static int prefixSumApproach(int[] nums, int k) {
        int[] prefix = buildPrefix(nums);
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int sum = prefix[j + 1] - prefix[i];
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }

    // Approach 4: Store all subarray sum frequencies.
    // O(n^2) expected time, O(n^2) worst-case space; unnecessary for one target.
    public static int prefixSumFrequencyApproach(int[] nums, int k) {
        int[] prefix = buildPrefix(nums);
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int sum = prefix[j + 1] - prefix[i];
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }
        return map.getOrDefault(k, 0);
    }

    // Approach 5: One-pass prefix sum + HashMap | O(n) expected time, O(n) space.
    public static int optimalApproach(int[] nums, int k) {
        int count = 0;
        int prefixSum = 0;
        Map<Integer, Integer> map = new HashMap<>();

        // Empty prefix handles subarrays starting at index 0.
        map.put(0, 1);

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            // Count previous prefixes that produce a subarray sum of k.
            int required = prefixSum - k;
            count += map.getOrDefault(required, 0);

            // Search before insertion to avoid counting an empty subarray.
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{1, 1, 1}, {1, 2, 3}, {1, -1, 0}, {0, 0, 0},
                {-1, -1, 1}, {5}, {1, 2}};
        int[] targets = {2, 3, 0, 0, -1, 5, 9};
        int[] expected = {2, 2, 3, 6, 3, 1, 0};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            int k = targets[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums) + ", k = " + k);
            check("Brute force", bruteForce(nums, k), expected[i]);
            check("Running sum", runningSumApproach(nums, k), expected[i]);
            check("Prefix sum array", prefixSumApproach(nums, k), expected[i]);
            check("All sum frequencies", prefixSumFrequencyApproach(nums, k), expected[i]);
            check("Optimal", optimalApproach(nums, k), expected[i]);
        }
        System.out.println("\nAll 35 checks passed.");
    }
}
