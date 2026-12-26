package _01_arrays;

import java.util.*;

/**
 * LeetCode 1207: Unique Number of Occurrences (Easy).
 * https://leetcode.com/problems/unique-number-of-occurrences/
 * Determine whether the frequencies of all distinct values are different.
 * Constraints: 1 <= N <= 1000, -1000 <= arr[i] <= 1000.
 * Example: [1, 2, 2, 1, 1, 3] -> true (frequencies: 3, 2, 1).
 */
public class _12_UniqueNumberOfOccurrences {

    // Approach 1: Nested loops. Time: O(N^2); space: O(N).
    public static boolean bruteForce(int[] arr) {
        boolean[] visited = new boolean[arr.length];
        List<Integer> frequencies = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) continue;
            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            frequencies.add(count);
        }
        for (int i = 0; i < frequencies.size(); i++) {
            for (int j = i + 1; j < frequencies.size(); j++) {
                if (frequencies.get(i).equals(frequencies.get(j))) return false;
            }
        }
        return true;
    }

    // Approach 2: Sorting both input and frequencies. Modifies input.
    // Time: O(N log N); auxiliary space: O(N).
    public static boolean sortingApproach(int[] arr) {
        if (arr.length == 0) return true;
        Arrays.sort(arr);
        List<Integer> frequencies = new ArrayList<>();
        int count = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                frequencies.add(count);
                count = 1;
            }
        }
        frequencies.add(count);
        Collections.sort(frequencies);
        for (int i = 1; i < frequencies.size(); i++) {
            if (frequencies.get(i).equals(frequencies.get(i - 1))) return false;
        }
        return true;
    }

    private static Map<Integer, Integer> countFrequencies(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return map;
    }

    // Approach 3: HashMap + HashSet using contains().
    // Expected time: O(N); space: O(K), K distinct values.
    public static boolean containsApproach(int[] arr) {
        Map<Integer, Integer> map = countFrequencies(arr);
        Set<Integer> set = new HashSet<>();
        for (int freq : map.values()) {
            if (set.contains(freq)) return false;
            set.add(freq);
        }
        return true;
    }

    // Approach 4: HashMap + HashSet.add() (recommended).
    // add() returns false if the set already contains the value.
    // Expected time: O(N); space: O(K).
    public static boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> map = countFrequencies(arr);
        Set<Integer> set = new HashSet<>();
        for (int freq : map.values()) {
            if (!set.add(freq)) return false;
        }
        return true;
    }

    // Approach 5: Compare map size with set size.
    // Expected time: O(N); space: O(K).
    public static boolean compareSizes(int[] arr) {
        Map<Integer, Integer> map = countFrequencies(arr);
        Set<Integer> set = new HashSet<>(map.values());
        return map.size() == set.size();
    }

    // Approach 6: Frequency array + boolean array (constraint-based).
    // Offset by 1000 to support negative values.
    // Time and auxiliary space: O(N + R), R = 2001.
    public static boolean frequencyArrayApproach(int[] arr) {
        int[] freq = new int[2001];
        for (int num : arr) {
            freq[num + 1000]++;
        }
        boolean[] seen = new boolean[arr.length + 1];
        for (int count : freq) {
            if (count == 0) continue;
            if (seen[count]) return false;
            seen[count] = true;
        }
        return true;
    }

    private static void check(boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        int[][] inputs = {{1, 2, 2, 1, 1, 3}, {1, 2}, {5}, {5, 5, 5, 5},
                {1, 2, 3, 4}, {1, 1, 2, 2}, {-1, -1, 0}, {0, 0, 0},
                {-1000, 1000, 1000}, {-3, 0, 1, -3, 1, 1, 1, -3, 10, 0}};
        boolean[] expected = {true, false, true, true, false, false, true, true, true, true};
        for (int i = 0; i < inputs.length; i++) {
            int[] arr = inputs[i];
            check(bruteForce(arr), expected[i]);
            check(sortingApproach(arr.clone()), expected[i]);
            check(containsApproach(arr), expected[i]);
            check(uniqueOccurrences(arr), expected[i]);
            check(compareSizes(arr), expected[i]);
            check(frequencyArrayApproach(arr), expected[i]);
        }
        System.out.println("All 60 checks passed.");
    }
}
