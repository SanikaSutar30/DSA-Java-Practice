package _08_binarysearch;

import java.util.Arrays;

/**
 * LeetCode 33: Search in Rotated Sorted Array.
 * Values are distinct, and the array is an ascending sorted array
 * rotated at an unknown pivot. Return the target index or -1.
 */
public class _1_SearchInRotatedSortedArray {

    // Approach 1: Linear search (brute force).
    // Time Complexity: O(N)
    // Space Complexity: O(1)
    public static int bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Approach 2: Find pivot + normal binary search.
    // Time Complexity: O(log N)
    // Space Complexity: O(1)
    public static int pivotApproach(int[] nums, int target) {
        int n = nums.length;
        if (n == 0) {
            return -1;
        }

        // Find the index of the smallest element.
        int pivot = findPivot(nums);

        // Search the appropriate sorted portion.
        if (target >= nums[pivot] && target <= nums[n - 1]) {
            return binarySearch(nums, pivot, n - 1, target);
        }
        return binarySearch(nums, 0, pivot - 1, target);
    }

    // Find the smallest element's index using binary search.
    // Returns 0 when the nonempty array is not rotated.
    public static int findPivot(int[] nums) {
        if (nums.length == 0) {
            return -1;
        }
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                // Minimum must be strictly to the right of mid.
                left = mid + 1;
            } else {
                // Mid itself might be the minimum.
                right = mid;
            }
        }
        return left;
    }

    private static int binarySearch(int[] nums, int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    // Approach 3: Modified binary search (recursive).
    // Time Complexity: O(log N)
    // Space Complexity: O(log N) - recursion stack.
    public static int recursiveApproach(int[] nums, int target) {
        return modifiedBinarySearch(nums, target, 0, nums.length - 1);
    }

    private static int modifiedBinarySearch(int[] nums, int target, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;
        if (nums[mid] == target) {
            return mid;
        }

        if (nums[left] <= nums[mid]) {
            // Left half is sorted.
            if (nums[left] <= target && target < nums[mid]) {
                return modifiedBinarySearch(nums, target, left, mid - 1);
            }
            return modifiedBinarySearch(nums, target, mid + 1, right);
        } else {
            // Right half is sorted.
            if (nums[mid] < target && target <= nums[right]) {
                return modifiedBinarySearch(nums, target, mid + 1, right);
            }
            return modifiedBinarySearch(nums, target, left, mid - 1);
        }
    }

    // Approach 4: Modified binary search (iterative optimal).
    // Time Complexity: O(log N)
    // Space Complexity: O(1)
    public static int optimalApproach(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {
                // Left half is sorted; check its target range.
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // Right half is sorted; check its target range.
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {4, 5, 6, 7, 0, 1, 2},
                {4, 5, 6, 7, 0, 1, 2},
                {1}, {1}, {1, 2, 3, 4, 5}, {3, 1},
                {9, 10, 11, 0, 1, 2, 3, 4, 5, 6, 7, 8},
                {7, 8, 9, 0, 1, 2, 3, 4, 5, 6},
                {8, 9, 10, 11, 0, 1, 2, 3, 4, 5, 6, 7},
                {-1, 0, -5, -3}, {2, 3, 4, 1}, {}
        };
        int[] targets = {0, 3, 0, 1, 4, 1, 7, 8, 11, -5, 1, 5};
        int[] expected = {4, -1, -1, 0, 3, 1, 10, 1, 3, 2, 3, -1};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            int target = targets[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums)
                    + ", target = " + target);

            check("Brute force", bruteForce(nums, target), expected[i]);
            check("Pivot + binary search", pivotApproach(nums, target), expected[i]);
            check("Recursive modified binary search", recursiveApproach(nums, target), expected[i]);
            check("Iterative modified binary search", optimalApproach(nums, target), expected[i]);
        }
        System.out.println("\nAll 48 checks passed.");
    }
}
