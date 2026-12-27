package _01_arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.ToIntFunction;

/**
 * LeetCode 287: Find the Duplicate Number.
 * Length n + 1, values 1..n; exactly one distinct value repeats.
 * The duplicate may occur more than twice.
 * Required: do not modify nums and use O(1) extra space.
 * N denotes the array length. Some methods are included for practice only.
 */
public class _15_FindTheDuplicateNumber {

    // Approach 1: Brute force | O(N^2) time, O(1) space.
    // Meets the space and mutation constraints but may time out.
    public static int bruteForce(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return nums[i];
                }
            }
        }
        return -1;
    }

    // Approach 2: Sorting | O(N log N) time, sort-dependent auxiliary space.
    // Modifies the original array; violates the problem requirement.
    public static int sortingApproach(int[] nums) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return nums[i];
            }
        }
        return -1;
    }

    // Sorting a copy | O(N log N) time, O(N) extra space.
    // Preserves input but violates the constant-space requirement.
    public static int sortingCopy(int[] nums) {
        return sortingApproach(nums.clone());
    }

    // Approach 3a: HashMap frequency | O(N) expected time, O(N) space.
    public static int hashMapFrequency(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) == 2) {
                return num;
            }
        }
        return -1;
    }

    // Approach 3b: HashMap membership | O(N) expected time, O(N) space.
    public static int hashMapContainsKey(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            if (map.containsKey(num)) {
                return num;
            }
            map.put(num, 1);
        }
        return -1;
    }

    // Approach 4a: HashSet contains | O(N) expected time, O(N) space.
    public static int hashSetContains(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }
        return -1;
    }

    // Approach 4b: HashSet add | O(N) expected time, O(N) space.
    public static int hashSetAdd(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            // add returns false if the element already exists.
            if (!set.add(num)) {
                return num;
            }
        }
        return -1;
    }

    // Approach 5a: Two-pass frequency array | O(N) time, O(N) space.
    public static int frequencyTwoPass(int[] nums) {
        int[] frequency = new int[nums.length];
        for (int num : nums) {
            frequency[num]++;
        }
        for (int i = 1; i < frequency.length; i++) {
            if (frequency[i] > 1) {
                return i;
            }
        }
        return -1;
    }

    // Approach 5b: One-pass frequency array | O(N) time, O(N) space.
    public static int frequencyOnePass(int[] nums) {
        int[] frequency = new int[nums.length];
        for (int num : nums) {
            if (++frequency[num] > 1) {
                return num;
            }
        }
        return -1;
    }

    // Approach 6: Negative marking | O(N) time, O(1) space.
    // Modifies input; included for practice, not a constraint-compliant solution.
    public static int negativeMarking(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]);
            if (nums[index] < 0) {
                return index;
            }
            nums[index] = -nums[index];
        }
        return -1;
    }

    // Approach 7: Cyclic sort | O(N) time, O(1) space.
    // Modifies input; each successful swap puts a value into its correct slot.
    public static int cyclicSort(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correct = nums[i] - 1;
            if (i == correct) {
                i++;
            } else if (nums[i] == nums[correct]) {
                return nums[i];
            } else {
                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
        }
        return -1;
    }

    // Approach 8: Binary search on values | O(N log N) time, O(1) space.
    // Does not modify input. Count values <= mid, not sorted array indices.
    public static int binarySearchValues(int[] nums) {
        int low = 1;
        int high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = 0;
            for (int num : nums) {
                if (num <= mid) {
                    count++;
                }
            }
            // Pigeonhole principle: excess count places duplicate in lower range.
            if (count > mid) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    // Approach 9: Bit counting | O(N log N) time, O(1) space.
    // Fixed-width Java int uses at most 31 relevant bit positions.
    // Does not modify input; works even when the duplicate occurs > 2 times.
    public static int bitCounting(int[] nums) {
        int n = nums.length - 1;
        int duplicate = 0;
        for (int bit = 0; (1L << bit) <= n; bit++) {
            int mask = 1 << bit;
            int expectedCount = 0;
            int actualCount = 0;
            for (int i = 1; i <= n; i++) {
                if ((i & mask) != 0) {
                    expectedCount++;
                }
            }
            for (int num : nums) {
                if ((num & mask) != 0) {
                    actualCount++;
                }
            }
            // Extra copies of the duplicate outweigh the missing values.
            if (actualCount > expectedCount) {
                duplicate |= mask;
            }
        }
        return duplicate;
    }

    // Approach 10: Floyd's cycle detection | O(N) time, O(1) space.
    // Optimal: preserves input, uses constant extra space and linear time.
    public static int floydCycleDetection(int[] nums) {
        int slow = 0;
        int fast = 0;

        // Phase 1: Find a meeting point inside the cycle.
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: Find the cycle entrance (the duplicate).
        slow = 0;
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    public static void main(String[] args) {
        int[][] inputs = {
            {1, 3, 4, 2, 2},
            {3, 1, 3, 4, 2},
            {3, 3, 3, 3, 3},
            {1, 1},
            {1, 1, 2, 3},
            {1, 2, 3, 3},
            {2, 2, 2, 4, 5, 2},
            {5, 1, 2, 3, 4, 5}
        };
        int[] expected = {2, 3, 3, 1, 1, 3, 2, 5};

        String[] names = {
            "Brute force", "Sorting", "Sorting copy", "HashMap frequency",
            "HashMap containsKey", "HashSet contains", "HashSet add",
            "Two-pass frequency", "One-pass frequency", "Negative marking",
            "Cyclic sort", "Binary search on values", "Bit counting", "Floyd cycle detection"
        };
        List<ToIntFunction<int[]>> methods = List.of(
            _15_FindTheDuplicateNumber::bruteForce,
            _15_FindTheDuplicateNumber::sortingApproach,
            _15_FindTheDuplicateNumber::sortingCopy,
            _15_FindTheDuplicateNumber::hashMapFrequency,
            _15_FindTheDuplicateNumber::hashMapContainsKey,
            _15_FindTheDuplicateNumber::hashSetContains,
            _15_FindTheDuplicateNumber::hashSetAdd,
            _15_FindTheDuplicateNumber::frequencyTwoPass,
            _15_FindTheDuplicateNumber::frequencyOnePass,
            _15_FindTheDuplicateNumber::negativeMarking,
            _15_FindTheDuplicateNumber::cyclicSort,
            _15_FindTheDuplicateNumber::binarySearchValues,
            _15_FindTheDuplicateNumber::bitCounting,
            _15_FindTheDuplicateNumber::floydCycleDetection
        );

        int checks = 0;
        for (int t = 0; t < inputs.length; t++) {
            System.out.println("\nTest " + (t + 1) + ": " + Arrays.toString(inputs[t]));
            for (int m = 0; m < methods.size(); m++) {
                // Each method receives a fresh copy, including mutating approaches.
                int[] input = inputs[t].clone();
                int actual = methods.get(m).applyAsInt(input);
                if (actual != expected[t]) {
                    throw new AssertionError(names[m] + ": expected " + expected[t] + ", got " + actual);
                }
                // Only these three implementations intentionally mutate the input.
                if (m != 1 && m != 9 && m != 10 && !Arrays.equals(input, inputs[t])) {
                    throw new AssertionError(names[m] + " unexpectedly modified its input");
                }
                System.out.println(names[m] + ": " + actual + " PASS");
                checks++;
            }
        }
        System.out.println("\nAll " + checks + " result checks passed.");
    }
}
