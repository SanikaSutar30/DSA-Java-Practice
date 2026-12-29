package _01_arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** LeetCode 169: Majority Element. A majority (> n/2) is guaranteed. */
public class _23_MajorityElement {

    // Approach 1: Brute force frequency counting. TC: O(n^2), SC: O(1).
    public static int bruteForce(int[] nums) {
        for (int candidate : nums) {
            int count = 0;
            for (int num : nums) if (num == candidate) count++;
            if (count > nums.length / 2) return candidate;
        }
        throw new IllegalArgumentException("No majority");
    }

    // Approach 2: Sorting. TC: O(n log n), SC: O(n) for input copy.
    public static int sorting(int[] nums) {
        int[] copy = nums.clone();
        Arrays.sort(copy);
        return copy[copy.length / 2];
    }

    // Approach 3: Two-pass HashMap. TC: O(n) expected, SC: O(n).
    public static int hashMap(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) freq.put(num, freq.getOrDefault(num, 0) + 1);
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            if (e.getValue() > nums.length / 2) return e.getKey();
        }
        throw new IllegalArgumentException("No majority");
    }

    // Approach 4: One-pass HashMap with early return.
    // TC: O(n) expected, SC: O(n).
    public static int onePassHashMap(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);
            if (count > nums.length / 2) return num;
        }
        throw new IllegalArgumentException("No majority");
    }

    // Approach 5: Divide and conquer. TC: O(n log n), SC: O(log n).
    public static int divideAndConquer(int[] nums) {
        return majority(nums, 0, nums.length - 1);
    }

    private static int majority(int[] nums, int l, int r) {
        if (l == r) return nums[l];
        int mid = l + (r - l) / 2;
        int left = majority(nums, l, mid);
        int right = majority(nums, mid + 1, r);
        if (left == right) return left;

        int lc = 0, rc = 0;
        for (int i = l; i <= r; i++) {
            if (nums[i] == left) lc++;
            if (nums[i] == right) rc++;
        }
        return lc > rc ? left : right;
    }

    // Approach 6: Bit counting (including sign bit).
    // TC: O(32 * n) = O(n), SC: O(1).
    public static int bitCounting(int[] nums) {
        int result = 0;
        for (int bit = 0; bit < 32; bit++) {
            int mask = 1 << bit;
            int count = 0;
            for (int num : nums) if ((num & mask) != 0) count++;
            if (count > nums.length / 2) result |= mask;
        }
        return result;
    }

    // Approach 7: Boyer-Moore Voting (optimal). TC: O(n), SC: O(1).
    public static int boyerMoore(int[] nums) {
        int candidate = 0, count = 0;
        for (int num : nums) {
            if (count == 0) candidate = num;
            count += num == candidate ? 1 : -1;
        }
        // No verification pass is required when a majority is guaranteed.
        return candidate;
    }

    private static void check(String name, int actual, int expected) {
        if (actual != expected) throw new AssertionError(name + ": expected "
                + expected + ", got " + actual);
        System.out.println(name + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {{3,2,3}, {2,2,1,1,1,2,2}, {1},
                {-7,2,-7}, {0,0,1}, {5,5,5}, {1,2,1,3,1},
                {Integer.MIN_VALUE,0,Integer.MIN_VALUE}};
        int[] expected = {3,2,1,-7,0,5,1,Integer.MIN_VALUE};
        for (int i = 0; i < inputs.length; i++) {
            int[] a = inputs[i];
            System.out.println("\nTest " + (i+1) + ": " + Arrays.toString(a));
            check("Brute force", bruteForce(a), expected[i]);
            check("Sorting", sorting(a), expected[i]);
            check("HashMap", hashMap(a), expected[i]);
            check("One-pass HashMap", onePassHashMap(a), expected[i]);
            check("Divide and conquer", divideAndConquer(a), expected[i]);
            check("Bit counting", bitCounting(a), expected[i]);
            check("Boyer-Moore", boyerMoore(a), expected[i]);
        }
        System.out.println("\nAll 56 checks passed.");
    }
}
