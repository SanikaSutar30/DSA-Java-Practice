package _01_arrays;

import java.util.*;

/**
 * Infosys SP/DSE mock practice Q2 (Easy).
 * Count the occurrences of each distinct element in an integer array.
 * Constraints: 1 <= N <= 100000.
 * Example: [1, 2, 2, 3, 3, 3] -> {1=1, 2=2, 3=3}.
 */
public class _11_FrequencyOfElements {

    // Approach 1: Nested loops with visited array.
    // Time: O(N^2). Auxiliary space: O(N), excluding result.
    public static Map<Integer, Integer> bruteForce(int[] arr) {
        boolean[] visited = new boolean[arr.length];
        Map<Integer, Integer> result = new LinkedHashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            result.put(arr[i], count);
        }
        return result;
    }

    // Approach 2: Sorting + consecutive counting. Modifies input.
    // Time: O(N log N). Counting uses O(1) auxiliary space excluding
    // the result and sorting overhead.
    public static Map<Integer, Integer> sortingApproach(int[] arr) {
        Arrays.sort(arr);
        return sortedArrayApproach(arr);
    }

    // Follow-up: Already sorted array. Time: O(N); space O(1), excluding result.
    public static Map<Integer, Integer> sortedArrayApproach(int[] arr) {
        Map<Integer, Integer> result = new LinkedHashMap<>();
        if (arr.length == 0) {
            return result;
        }
        int count = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                result.put(arr[i - 1], count);
                count = 1;
            }
        }
        result.put(arr[arr.length - 1], count);
        return result;
    }

    // Approach 3: Frequency array for small nonnegative value ranges.
    // Time: O(N + R), auxiliary space: O(R), where R = max + 1.
    // Avoid this approach when values are negative or the range is large.
    public static Map<Integer, Integer> frequencyArrayApproach(int[] arr) {
        if (arr.length == 0) {
            return new LinkedHashMap<>();
        }
        int max = 0;
        for (int num : arr) {
            if (num < 0 || num == Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Requires a small nonnegative range");
            }
            if (num > max) {
                max = num;
            }
        }
        int[] freq = new int[max + 1];
        for (int num : arr) {
            freq[num]++;
        }
        Map<Integer, Integer> result = new LinkedHashMap<>();
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                result.put(i, freq[i]);
            }
        }
        return result;
    }

    // Approach 4: HashMap (optimal for arbitrary integer values).
    // Expected time: O(N); space: O(K) for K distinct elements.
    public static Map<Integer, Integer> hashMapApproach(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return map;
    }

    // Equivalent HashMap implementation using containsKey().
    public static Map<Integer, Integer> containsKeyApproach(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }
        return map;
    }

    // Approach 5: TreeMap, sorted key order. Time: O(N log(K+1)); space: O(K).
    public static Map<Integer, Integer> treeMapApproach(int[] arr) {
        Map<Integer, Integer> map = new TreeMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return map;
    }

    // Follow-up: preserve first occurrence order. Expected time O(N); space O(K).
    public static Map<Integer, Integer> linkedHashMapApproach(int[] arr) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        for (int num : arr) {
            map.merge(num, 1, Integer::sum);
        }
        return map;
    }

    private static void check(Map<Integer, Integer> actual, Map<Integer, Integer> expected) {
        if (!actual.equals(expected)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        int[][] inputs = {{1, 2, 2, 3, 3, 3}, {5, 5, 5, 5}, {1, 2, 3, 4},
                {-1, -1, -2, 0}, {7}, {0, 0, 0}, {1000000000, 1, 1}};
        List<Map<Integer, Integer>> expected = List.of(
                Map.of(1, 1, 2, 2, 3, 3), Map.of(5, 4), Map.of(1, 1, 2, 1, 3, 1, 4, 1),
                Map.of(-1, 2, -2, 1, 0, 1), Map.of(7, 1), Map.of(0, 3), Map.of(1000000000, 1, 1, 2));
        int checks = 0;
        for (int i = 0; i < inputs.length; i++) {
            int[] arr = inputs[i];
            Map<Integer, Integer> want = expected.get(i);
            check(bruteForce(arr), want);
            check(sortingApproach(arr.clone()), want);
            check(hashMapApproach(arr), want);
            check(containsKeyApproach(arr), want);
            check(treeMapApproach(arr), want);
            check(linkedHashMapApproach(arr), want);
            checks += 6;
            if (i != 3 && i != 6) {
                check(frequencyArrayApproach(arr), want);
                checks++;
            }
        }
        System.out.println("All " + checks + " checks passed.");
    }
}
