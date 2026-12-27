package _01_arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 442: Find All Duplicates in an Array.
 * Given values in [1, n], each occurring once or twice,
 * return all values that occur twice in any order.
 * Space complexities below exclude the returned list.
 */
public class _14_FindAllDuplicatesInAnArray {

    // Approach 1: Brute force | O(N^2) time, O(1) auxiliary space.
    public static List<Integer> bruteForce(int[] nums) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    result.add(nums[i]);
                    break;
                }
            }
        }
        return result;
    }

    // Approach 2: Sorting | O(N log N) time, sorting-dependent auxiliary space.
    // Modifies the input array.
    public static List<Integer> sortingApproach(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Arrays.sort(nums);

        // Equal values become adjacent after sorting.
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                result.add(nums[i]);
            }
        }
        return result;
    }

    // Approach 3, Method 1: Two-pass HashMap | O(N) expected time, O(N) space.
    public static List<Integer> twoPassHashMap(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) == 2) {
                result.add(key);
            }
        }
        return result;
    }

    // Approach 3, Method 2: One-pass HashMap | O(N) expected time, O(N) space.
    public static List<Integer> onePassHashMap(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) == 2) {
                result.add(num);
            }
        }
        return result;
    }

    // Approach 4, Method 1: HashSet contains() | O(N) expected time, O(N) space.
    public static List<Integer> hashSetApproach(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (set.contains(num)) {
                result.add(num);
            } else {
                set.add(num);
            }
        }
        return result;
    }

    // Approach 4, Method 2: HashSet add() | O(N) expected time, O(N) space.
    public static List<Integer> hashSetConcise(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            // add() returns false when the value already exists.
            if (!set.add(num)) {
                result.add(num);
            }
        }
        return result;
    }

    // Approach 5, Method 1: Two-pass frequency array | O(N) time, O(N) space.
    public static List<Integer> twoPassFrequencyArray(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int[] frequency = new int[nums.length + 1];

        for (int num : nums) {
            frequency[num]++;
        }

        for (int i = 1; i < frequency.length; i++) {
            if (frequency[i] == 2) {
                result.add(i);
            }
        }
        return result;
    }

    // Approach 5, Method 2: One-pass frequency array | O(N) time, O(N) space.
    public static List<Integer> onePassFrequencyArray(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int[] frequency = new int[nums.length + 1];

        for (int num : nums) {
            frequency[num]++;
            if (frequency[num] == 2) {
                result.add(num);
            }
        }
        return result;
    }

    // Approach 6: Cyclic sort | O(N) time, O(1) auxiliary space.
    // Modifies the input array.
    public static List<Integer> cyclicSortApproach(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int i = 0;

        while (i < nums.length) {
            int correctIndex = nums[i] - 1;

            // Place the current value at its correct index if possible.
            if (nums[i] != nums[correctIndex]) {
                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            } else {
                // Skip equal values to avoid an infinite loop.
                i++;
            }
        }

        // Every value in a wrong position is a duplicate.
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != j + 1) {
                result.add(nums[j]);
            }
        }
        return result;
    }

    // Approach 7: Negative marking (optimal) | O(N) time, O(1) auxiliary space.
    // Modifies the input array by making visited positions negative.
    public static List<Integer> optimalApproach(int[] nums) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            // Recover the original value and map it to a zero-based index.
            int index = Math.abs(nums[i]) - 1;

            if (nums[index] < 0) {
                // A negative sign means the value was already seen.
                result.add(index + 1);
            } else {
                nums[index] = -nums[index];
            }
        }
        return result;
    }

    // Optional: Restore original array after negative marking.
    // O(N) time and O(1) auxiliary space.
    public static List<Integer> negativeMarkingWithRestoration(int[] nums) {
        List<Integer> result = optimalApproach(nums);

        for (int i = 0; i < nums.length; i++) {
            nums[i] = Math.abs(nums[i]);
        }
        return result;
    }

    private static void check(String approach, List<Integer> actual, List<Integer> expected) {
        List<Integer> sorted = new ArrayList<>(actual);
        sorted.sort(Integer::compareTo);
        if (!sorted.equals(expected)) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {4, 3, 2, 7, 8, 2, 3, 1}, {1, 1, 2}, {1},
                {4, 3, 2, 1}, {2, 2}, {1, 1, 3, 3},
                {5, 2, 5, 4, 2}, {1, 2, 3, 4, 5, 6}
        };
        List<List<Integer>> expected = List.of(
                List.of(2, 3), List.of(1), List.of(), List.of(),
                List.of(2), List.of(1, 3), List.of(2, 5), List.of());

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            List<Integer> answer = expected.get(i);
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));

            check("Brute force", bruteForce(nums), answer);
            check("Sorting", sortingApproach(nums.clone()), answer);
            check("Two-pass HashMap", twoPassHashMap(nums), answer);
            check("One-pass HashMap", onePassHashMap(nums), answer);
            check("HashSet contains", hashSetApproach(nums), answer);
            check("HashSet add", hashSetConcise(nums), answer);
            check("Two-pass frequency array", twoPassFrequencyArray(nums), answer);
            check("One-pass frequency array", onePassFrequencyArray(nums), answer);
            check("Cyclic sort", cyclicSortApproach(nums.clone()), answer);
            check("Negative marking", optimalApproach(nums.clone()), answer);

            int[] restored = nums.clone();
            check("Negative marking with restoration", negativeMarkingWithRestoration(restored), answer);
            if (!Arrays.equals(nums, restored)) {
                throw new AssertionError("Input restoration failed");
            }
        }
        System.out.println("\nAll 88 result checks and 8 restoration checks passed.");
    }
}
