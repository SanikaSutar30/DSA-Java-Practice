package _01_arrays;


/*
 * Problem: 136. Single Number
 * Platform: LeetCode
 * Difficulty: Easy
 * Topic: Array, HashMap, Bit Manipulation
 *
 * Problem Link:
 * https://leetcode.com/problems/single-number/
 *
 * ================= PROBLEM STATEMENT =================
 *
 * Given a non-empty array of integers nums, every
 * element appears twice except for one element.
 *
 * Find the element that appears only once.
 *
 * You must implement a solution with linear runtime
 * complexity and use only constant extra space.
 *
 * ================= INPUT AND OUTPUT ==================
 *
 * Example 1:
 * Input: nums = [2, 2, 1]
 * Output: 1
 *
 * Example 2:
 * Input: nums = [4, 1, 2, 1, 2]
 * Output: 4
 *
 * Example 3:
 * Input: nums = [1]
 * Output: 1
 *
 * ==================== CONSTRAINTS ====================
 *
 * 1 <= nums.length <= 3 * 10^4
 * -3 * 10^4 <= nums[i] <= 3 * 10^4
 *
 * Each element appears twice except for one element,
 * which appears exactly once.
 *
 * ===================== APPROACHES ====================
 *
 * 1. Brute Force - Nested Loops
 * 2. Better Approach - HashMap
 * 3. Optimal Approach - XOR
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class _1_SingleNumber {

    // ================================================
    // APPROACH 1: BRUTE FORCE
    // ================================================

    /*
     * Logic:
     * 1. Pick each element from the array.
     * 2. Search for that element in the entire array.
     * 3. Skip comparing the element with itself.
     * 4. If a duplicate is found, increase count.
     * 5. If count is zero, return that element.
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */

    public static int bruteForce(int[] nums) {

        for (int i = 0; i < nums.length; i++) {

            int count = 0;

            for (int j = 0; j < nums.length; j++) {

                if (i != j && nums[i] == nums[j]) {
                    count++;
                    break;
                }
            }

            if (count == 0) {
                return nums[i];
            }
        }

        return -1;
    }

    // ================================================
    // APPROACH 2: BETTER APPROACH - HASHMAP
    // ================================================

    /*
     * Logic:
     * 1. Create a HashMap to store element frequencies.
     * 2. Traverse the array.
     * 3. Store each element and its occurrence count.
     * 4. Traverse the HashMap.
     * 5. Return the element whose frequency is 1.
     *
     * Time Complexity: O(n) - Expected
     * Space Complexity: O(n)
     */

    public static int betterApproach(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return -1;
    }

    // ================================================
    // APPROACH 3: OPTIMAL APPROACH - XOR
    // ================================================

    /*
     * XOR Properties:
     *
     * 1. a ^ a = 0
     * 2. a ^ 0 = a
     * 3. a ^ b = b ^ a
     * 4. (a ^ b) ^ c = a ^ (b ^ c)
     *
     * Logic:
     * 1. Initialize xor = 0.
     * 2. Traverse each element of the array.
     * 3. Perform XOR with every element.
     * 4. Duplicate elements cancel each other.
     * 5. Only the single element remains.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */

    public static int optimalApproach(int[] nums) {

        int xor = 0;

        for (int num : nums) {

            xor = xor ^ num;
        }

        return xor;
    }

    // ================================================
    // MAIN METHOD - LOCAL EXECUTION
    // ================================================

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {

            nums[i] = sc.nextInt();
        }

        System.out.println("\n===== RESULTS =====");

        System.out.println(
                "Brute Force      : " + bruteForce(nums));

        System.out.println(
                "Better (HashMap) : " + betterApproach(nums));

        System.out.println(
                "Optimal (XOR)    : " + optimalApproach(nums));

        sc.close();
    }
}
