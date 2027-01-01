package _01_arrays;

import java.util.*;

/** LeetCode 229: Return elements occurring more than n/3 times, sorted. */
public class _25_MajorityElementII {
    // Approach 1: Nested loops. TC O(n^2), SC O(1).
    public static List<Integer> bruteForce(int[] nums) {
        List<Integer> result = new ArrayList<>();
        for (int num : nums) {
            if (result.contains(num)) continue;
            int count = 0;
            for (int x : nums) if (x == num) count++;
            if (count > nums.length / 3) result.add(num);
            if (result.size() == 2) break;
        }
        Collections.sort(result);
        return result;
    }

    // Approach 2: Sorting + frequency counting. TC O(n log n), SC O(n) for copy.
    public static List<Integer> sorting(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < a.length;) {
            int j = i + 1;
            while (j < a.length && a[j] == a[i]) j++;
            if (j - i > a.length / 3) result.add(a[i]);
            i = j;
        }
        return result;
    }

    // Approach 3: Two-pass HashMap. TC O(n) expected, SC O(n).
    public static List<Integer> hashMap(int[] nums) {
        Map<Integer,Integer> freq = new HashMap<>();
        for (int num : nums) freq.merge(num, 1, Integer::sum);
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer,Integer> e : freq.entrySet())
            if (e.getValue() > nums.length / 3) result.add(e.getKey());
        Collections.sort(result);
        return result;
    }

    // Approach 4: One-pass HashMap. Add exactly at threshold+1.
    // TC O(n) expected, SC O(n).
    public static List<Integer> onePassHashMap(int[] nums) {
        Map<Integer,Integer> freq = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        for (int num : nums) {
            int count = freq.merge(num, 1, Integer::sum);
            if (count == nums.length / 3 + 1) result.add(num);
            if (result.size() == 2) break;
        }
        Collections.sort(result);
        return result;
    }

    // Approach 5: Extended Boyer-Moore (optimal). TC O(n), SC O(1).
    public static List<Integer> majorityElement(int[] nums) {
        int candidate1 = 0, candidate2 = 0, count1 = 0, count2 = 0;
        // Find two potential candidates.
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
            else if (count1 == 0) { candidate1 = num; count1 = 1; }
            else if (count2 == 0) { candidate2 = num; count2 = 1; }
            else { count1--; count2--; }
        }
        // Verify actual frequencies: majority is not guaranteed.
        count1 = count2 = 0;
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }
        List<Integer> result = new ArrayList<>();
        if (count1 > nums.length / 3) result.add(candidate1);
        if (count2 > nums.length / 3) result.add(candidate2);
        Collections.sort(result);
        return result;
    }

    public static void main(String[] args) {
        int[][] inputs = {{1,2,1,1,3,2},{1,2,1,1,3,2,2},{1,2,1,1,3,2,2,3},
                {1,2,3,4},{1},{2,1},{0,0,0,1},{-1,-1,2,2,3},{0}};
        List<List<Integer>> expected = List.of(List.of(1),List.of(1,2),List.of(1,2),
                List.of(),List.of(1),List.of(1,2),List.of(0),List.of(-1,2),List.of(0));
        for (int i = 0; i < inputs.length; i++) {
            int[] a = inputs[i];
            for (List<Integer> value : List.of(bruteForce(a),sorting(a),hashMap(a),
                    onePassHashMap(a),majorityElement(a)))
                if (!value.equals(expected.get(i))) throw new AssertionError(value);
            System.out.println("Test " + (i + 1) + ": PASS");
        }
    }
}
