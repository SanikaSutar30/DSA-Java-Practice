package _01_arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** LeetCode 3731: Find Missing Elements. Values are unique and in [1, 100]. */
public class _8_FindMissingElements {

    // N = array length, R = max - min + 1, M = number of missing elements.
    // Auxiliary-space bounds exclude the returned result list.

    // Approach 1: Brute force | O(N * R) time, O(1) auxiliary space.
    public static List<Integer> bruteForce(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        // Search for each integer in the original range.
        for (int i = min; i <= max; i++) {
            boolean found = false;
            for (int num : nums) {
                if (num == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                result.add(i);
            }
        }
        return result;
    }

    // Approach 2: Sorting | O(N log N + M) time, space depends on sorting.
    // Modifies the original array.
    public static List<Integer> sortingApproach(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Arrays.sort(nums);

        // Generate missing numbers between adjacent values.
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = nums[i] + 1; j < nums[i + 1]; j++) {
                result.add(j);
            }
        }
        return result;
    }

    // Approach 3: HashSet | O(N + R) expected time, O(N) auxiliary space.
    public static List<Integer> hashSetApproach(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        int min = nums[0];
        int max = nums[0];

        // Store existing elements and find the boundaries.
        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
            set.add(num);
        }

        for (int i = min; i <= max; i++) {
            if (!set.contains(i)) {
                result.add(i);
            }
        }
        return result;
    }

    // Approach 4: Frequency array | O(N + R) time, O(1) auxiliary space.
    // Fixed array size 101 is valid for the given constraints.
    public static List<Integer> frequencyArrayApproach(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int[] frequency = new int[101];
        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
            frequency[num]++;
        }

        // A zero frequency means the number is missing.
        for (int i = min; i <= max; i++) {
            if (frequency[i] == 0) {
                result.add(i);
            }
        }
        return result;
    }

    private static void check(String approach, List<Integer> actual, List<Integer> expected) {
        if (!actual.equals(expected)) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{1, 4, 2, 5}, {7, 8, 6, 9}, {5, 1}, {99, 100},
                {97, 100}, {5, 1, 8}, {1, 100}};
        List<Integer> fullGap = new ArrayList<>();
        for (int i = 2; i < 100; i++) {
            fullGap.add(i);
        }

        List<List<Integer>> expected = List.of(
                List.of(3), List.of(), List.of(2, 3, 4), List.of(),
                List.of(98, 99), List.of(2, 3, 4, 6, 7), fullGap);

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected.get(i));
            check("Sorting", sortingApproach(nums.clone()), expected.get(i));
            check("HashSet", hashSetApproach(nums), expected.get(i));
            check("Frequency array", frequencyArrayApproach(nums), expected.get(i));
        }
        System.out.println("\nAll 28 checks passed.");
    }
}
