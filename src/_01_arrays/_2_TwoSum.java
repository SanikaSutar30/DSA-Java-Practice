package _01_arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** LeetCode 1: Two Sum. Return the original indices of two distinct elements. */
public class _2_TwoSum {

    // Approach 1: Brute force | O(n^2) time, O(1) auxiliary space.
    public static int[] bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[0];
    }

    // Approach 2: Sorting + two pointers | O(n log n) time, O(n) space.
    public static int[] sortingApproach(int[] nums, int target) {
        int[][] pairs = new int[nums.length][2];
        for (int i = 0; i < nums.length; i++) {
            pairs[i][0] = nums[i];
            pairs[i][1] = i; // Preserve the original index.
        }
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));
        int left = 0, right = pairs.length - 1;
        while (left < right) {
            int sum = pairs[left][0] + pairs[right][0];
            if (sum == target) {
                return new int[]{pairs[left][1], pairs[right][1]};
            } else if (sum > target) {
                right--;
            } else {
                left++;
            }
        }
        return new int[0];
    }

    // Approach 3: Two-pass HashMap | O(n) expected time, O(n) space.
    public static int[] twoPassHashMap(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < nums.length; i++) {
            Integer j = map.get(target - nums[i]);
            if (j != null && j != i) {
                return new int[]{i, j};
            }
        }
        return new int[0];
    }

    // Approach 4: One-pass HashMap | O(n) expected time, O(n) space.
    public static int[] optimalApproach(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            // Search earlier elements before inserting the current element.
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[0];
    }

    // Approach 5: Sorting + binary search | O(n log n) time, O(n) space.
    public static int[] sortingBinarySearchApproach(int[] nums, int target) {
        int n = nums.length;
        int[][] pairs = new int[n][2];

        // Preserve each value and its original index.
        for (int i = 0; i < n; i++) {
            pairs[i][0] = nums[i];
            pairs[i][1] = i;
        }

        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < n - 1; i++) {
            // Use long to avoid overflow while calculating the complement.
            long complement = (long) target - pairs[i][0];

            // Search only the remaining elements to avoid reusing an index.
            int j = binarySearch(pairs, i + 1, n - 1, complement);

            if (j != -1) {
                return new int[]{pairs[i][1], pairs[j][1]};
            }
        }

        return new int[0];
    }

    private static int binarySearch(int[][] pairs, int left, int right, long target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (pairs[mid][0] == target) {
                return mid;
            } else if (pairs[mid][0] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    private static void check(String approach, int[] actual, int[] expected) {
        int[] sorted = actual.clone();
        Arrays.sort(sorted);
        if (!Arrays.equals(sorted, expected)) {
            throw new AssertionError(approach + ": expected " + Arrays.toString(expected)
                    + ", got " + Arrays.toString(actual));
        }
        System.out.println(approach + ": " + Arrays.toString(actual) + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{2, 7, 11, 15}, {3, 2, 4}, {3, 3}, {-3, 4, 3, 90},
                {0, 4, 3, 0}, {1, 2, 3}, {3, 2, 4, 3}};
        int[] targets = {9, 6, 6, 0, 0, 10, 8};
        int[][] expected = {{0, 1}, {1, 2}, {0, 1}, {0, 2}, {0, 3}, {}, {}};
        // Last two tests exercise the optional no-solution fallback.
        for (int i = 0; i < inputs.length; i++) {
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(inputs[i])
                    + ", target = " + targets[i]);
            check("Brute force", bruteForce(inputs[i], targets[i]), expected[i]);
            check("Sorting + two pointers", sortingApproach(inputs[i], targets[i]), expected[i]);
            check("Two-pass HashMap", twoPassHashMap(inputs[i], targets[i]), expected[i]);
            check("One-pass HashMap", optimalApproach(inputs[i], targets[i]), expected[i]);
            check("Sorting + binary search", sortingBinarySearchApproach(inputs[i], targets[i]), expected[i]);
        }
        System.out.println("\nAll 35 checks passed.");
    }
}
