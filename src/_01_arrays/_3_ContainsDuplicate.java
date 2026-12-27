package _01_arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** LeetCode 217: Contains Duplicate. */
public class _3_ContainsDuplicate {

    // Approach 1: Brute force | O(n^2) time, O(1) space.
    public static boolean bruteForce(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                // Compare the current element with each remaining element.
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    // Approach 2: Sorting | O(n log n) time, auxiliary space depends on sort.
    // This approach modifies the input array.
    public static boolean sortingApproach(int[] nums) {
        // Sorting places equal elements next to each other.
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    // Approach 3: HashMap | O(n) expected time, O(n) space.
    public static boolean hashMapApproach(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            // A previously stored key indicates a duplicate.
            if (map.containsKey(nums[i])) {
                return true;
            }
            map.put(nums[i], 1);
        }
        return false;
    }

    // Approach 4: HashSet | O(n) expected time, O(n) space.
    public static boolean hashSetApproach(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            // Check membership before inserting the element.
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }

    // Approach 5: HashSet using add() | O(n) expected time, O(n) space.
    // add() returns true for a new element and false for a duplicate.
    public static boolean optimalApproach(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) {
                return true;
            }
        }
        return false;
    }

    private static void check(String approach, boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{1, 2, 3, 1}, {1, 2, 3, 4}, {1}, {5, 5},
                {-1, -2, -1}, {0, 0}, {1, 2, 3, 4, 4}};
        boolean[] expected = {true, false, false, true, true, true, true};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            check("Sorting", sortingApproach(nums.clone()), expected[i]);
            check("HashMap", hashMapApproach(nums), expected[i]);
            check("HashSet", hashSetApproach(nums), expected[i]);
            check("HashSet concise", optimalApproach(nums), expected[i]);
        }
        System.out.println("\nAll 35 checks passed.");
    }
}
