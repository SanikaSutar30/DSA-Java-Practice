package _08_binarysearch;

import java.util.Arrays;
import java.util.List;
import java.util.function.ToIntFunction;

/**
 * LeetCode 153: Find Minimum in Rotated Sorted Array.
 * The input is nonempty and contains distinct integers.
 * The required running time is O(log N).
 */
public class _2_FindMinimumInRotatedSortedArray {

    // Approach 1: Linear search | O(N) time, O(1) extra space.
    public static int linearSearch(int[] nums) {
        int min = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        return min;
    }

    // Approach 2: Sorting | O(N log N) time, sort-dependent auxiliary space.
    // Modifies the input and does not meet the logarithmic time requirement.
    public static int sortingApproach(int[] nums) {
        Arrays.sort(nums);
        return nums[0];
    }

    // Approach 3: Linear pivot search | O(N) worst-case time, O(1) space.
    public static int linearPivotSearch(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            // Minimum appears immediately after the descending pair.
            if (nums[i] > nums[i + 1]) {
                return nums[i + 1];
            }
        }
        // No rotation break: the first element is the minimum.
        return nums[0];
    }

    // Approach 4: Binary search with explicit pivot checks.
    // O(log N) time, O(1) extra space.
    public static int binarySearchPivot(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            // If the remaining interval is sorted, its first value is smallest.
            if (nums[low] <= nums[high]) {
                return nums[low];
            }

            int mid = low + (high - low) / 2;

            // Detect the pivot by checking both neighbors safely.
            if (mid < high && nums[mid] > nums[mid + 1]) {
                return nums[mid + 1];
            }
            if (mid > low && nums[mid] < nums[mid - 1]) {
                return nums[mid];
            }

            if (nums[mid] >= nums[low]) {
                // Left half is sorted; search the right half.
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Unreachable for a valid nonempty, rotated sorted array.
        throw new IllegalArgumentException("Invalid rotated sorted array");
    }

    // Approach 5: Modified binary search | O(log N) time, O(1) extra space.
    // Optimal: compare mid with the right endpoint, retaining mid if needed.
    public static int modifiedBinarySearch(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) {
                // The minimum must be strictly to the right of mid.
                low = mid + 1;
            } else {
                // Mid itself may be the minimum, so keep it in the interval.
                high = mid;
            }
        }
        return nums[low];
    }

    // Approach 6: Recursive binary search.
    // O(log N) time, O(log N) space for the recursive call stack.
    public static int recursiveBinarySearch(int[] nums) {
        return recursiveSearch(nums, 0, nums.length - 1);
    }

    private static int recursiveSearch(int[] nums, int low, int high) {
        if (low == high) {
            // Only one possible position remains.
            return nums[low];
        }

        int mid = low + (high - low) / 2;
        if (nums[mid] > nums[high]) {
            return recursiveSearch(nums, mid + 1, high);
        }
        return recursiveSearch(nums, low, mid);
    }

    public static void main(String[] args) {
        int[][] inputs = {
            {5, 6, 7, 1, 2, 3, 4},
            {3, 4, 5, 1, 2},
            {4, 5, 6, 7, 0, 1, 2},
            {11, 13, 15, 17},
            {1},
            {2, 1},
            {1, 2},
            {2, 3, 4, 5, 1},
            {5, 1, 2, 3, 4},
            {0, 2, 5, -8, -4, -1}
        };
        int[] expected = {1, 1, 0, 11, 1, 1, 1, 1, 1, -8};

        String[] names = {
            "Linear search", "Sorting", "Linear pivot search",
            "Binary pivot search", "Modified binary search",
            "Recursive binary search"
        };
        List<ToIntFunction<int[]>> methods = List.of(
            _2_FindMinimumInRotatedSortedArray::linearSearch,
            _2_FindMinimumInRotatedSortedArray::sortingApproach,
            _2_FindMinimumInRotatedSortedArray::linearPivotSearch,
            _2_FindMinimumInRotatedSortedArray::binarySearchPivot,
            _2_FindMinimumInRotatedSortedArray::modifiedBinarySearch,
            _2_FindMinimumInRotatedSortedArray::recursiveBinarySearch
        );

        int checks = 0;
        for (int t = 0; t < inputs.length; t++) {
            System.out.println("\nTest " + (t + 1) + ": " + Arrays.toString(inputs[t]));
            for (int m = 0; m < methods.size(); m++) {
                // Isolate the mutating sorting approach from all other tests.
                int[] input = inputs[t].clone();
                int result = methods.get(m).applyAsInt(input);
                if (result != expected[t]) {
                    throw new AssertionError(names[m] + ": expected " + expected[t] + ", got " + result);
                }
                if (m != 1 && !Arrays.equals(input, inputs[t])) {
                    throw new AssertionError(names[m] + " unexpectedly modified its input");
                }
                System.out.println(names[m] + ": " + result + " PASS");
                checks++;
            }
        }
        System.out.println("\nAll " + checks + " result checks passed.");
    }
}
