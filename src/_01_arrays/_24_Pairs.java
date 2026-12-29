package _01_arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * HackerRank Pairs: count unordered pairs with absolute difference k.
 * Assumes distinct array elements and k > 0, as in the problem.
 * Unlike Two Sum, the target is a difference rather than a sum.
 */
public class _24_Pairs {

    // Approach 1: Brute force. TC: O(n^2), SC: O(1).
    public static int bruteForce(int k, int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (Math.abs((long) arr[i] - arr[j]) == k) count++;
            }
        }
        return count;
    }

    // Approach 2: Sorting + binary search.
    // TC: O(n log n), SC: O(n) for a copy to preserve input.
    public static int sortingBinarySearch(int k, int[] arr) {
        int[] copy = arr.clone();
        Arrays.sort(copy);
        int count = 0;
        for (int num : copy) {
            long target = (long) num - k;
            if (binarySearch(copy, target)) count++;
        }
        return count;
    }

    private static boolean binarySearch(int[] arr, long target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return true;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return false;
    }

    // Approach 3: HashMap (one-pass, expected O(n) time, O(n) space).
    public static int hashMap(int k, int[] arr) {
        Map<Long, Integer> seen = new HashMap<>();
        int count = 0;
        for (int num : arr) {
            // Count pairs with earlier values on either side of num.
            long value = num;
            count += seen.getOrDefault(value - k, 0);
            count += seen.getOrDefault(value + k, 0);
            seen.put(value, seen.getOrDefault(value, 0) + 1);
        }
        return count;
    }

    private static void check(String name, int actual, int expected) {
        if (actual != expected) throw new AssertionError(name + ": expected "
                + expected + ", got " + actual);
        System.out.println(name + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{1,5,3,4,2}, {1,2,3,4}, {5}, {1,3,7},
                {-3,-1,1,3}, {9,1,5}, {Integer.MIN_VALUE, Integer.MAX_VALUE}};
        int[] k = {2,1,1,2,2,4,1};
        int[] expected = {3,3,0,1,3,2,0};
        for (int i = 0; i < inputs.length; i++) {
            System.out.println("\nTest " + (i+1) + ": " + Arrays.toString(inputs[i]));
            check("Brute force", bruteForce(k[i], inputs[i]), expected[i]);
            check("Sorting + binary search", sortingBinarySearch(k[i], inputs[i]), expected[i]);
            check("HashMap", hashMap(k[i], inputs[i]), expected[i]);
        }
        System.out.println("\nAll 21 checks passed.");
    }
}
