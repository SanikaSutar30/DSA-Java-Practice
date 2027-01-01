package _03_hashing;

import java.util.*;

/** LeetCode 2053: Kth Distinct String in an Array. Retain original order. */
public class _1_KthDistinctStringInAnArray {
    // Approach 1: Nested loops. TC O(n^2), SC O(1).
    public static String bruteForce(String[] arr, int k) {
        for (String s : arr) {
            int count = 0;
            for (String t : arr) if (s.equals(t)) count++;
            if (count == 1 && --k == 0) return s;
        }
        return "";
    }

    // Approach 2: Sorting + binary search for lower/upper bounds.
    // TC O(n log n), SC O(n). Sort a copy to preserve original order.
    public static String sortingBinarySearch(String[] arr, int k) {
        String[] sorted = arr.clone();
        Arrays.sort(sorted);
        for (String s : arr) {
            int first = lowerBound(sorted, s);
            int last = upperBound(sorted, s);
            if (last - first == 1 && --k == 0) return s;
        }
        return "";
    }

    private static int lowerBound(String[] a, String target) {
        int low = 0, high = a.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (a[mid].compareTo(target) < 0) low = mid + 1;
            else high = mid;
        }
        return low;
    }

    private static int upperBound(String[] a, String target) {
        int low = 0, high = a.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (a[mid].compareTo(target) <= 0) low = mid + 1;
            else high = mid;
        }
        return low;
    }

    // Approach 3: Two HashSets. TC O(n) expected, SC O(n).
    public static String twoHashSets(String[] arr, int k) {
        Set<String> seen = new HashSet<>(), repeated = new HashSet<>();
        for (String s : arr) if (!seen.add(s)) repeated.add(s);
        for (String s : arr)
            if (!repeated.contains(s) && --k == 0) return s;
        return "";
    }

    // Approach 4: LinkedHashMap retains first insertion order.
    // TC O(n) expected, SC O(n).
    public static String linkedHashMap(String[] arr, int k) {
        Map<String, Integer> freq = new LinkedHashMap<>();
        for (String s : arr) freq.merge(s, 1, Integer::sum);
        for (Map.Entry<String, Integer> e : freq.entrySet())
            if (e.getValue() == 1 && --k == 0) return e.getKey();
        return "";
    }

    // Approach 5: HashMap + two passes (recommended). TC O(n) expected, SC O(n).
    public static String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String s : arr) freq.merge(s, 1, Integer::sum);
        for (String s : arr)
            if (freq.get(s) == 1 && --k == 0) return s;
        return "";
    }

    public static void main(String[] args) {
        String[][] inputs = {{"d","b","c","b","c","a"},{"aaa","aa","a"},
                {"a","b","a"},{"a","a","b","b"},{"a"},{"c","b","a"},{"a","a","a","z"}};
        int[] ks = {2,1,3,1,1,2,1};
        String[] expected = {"a","aaa","","","a","b","z"};
        for (int i = 0; i < inputs.length; i++) {
            String[] a = inputs[i], original = a.clone();
            int k = ks[i];
            String[] answers = {bruteForce(a,k),sortingBinarySearch(a,k),
                    twoHashSets(a,k),linkedHashMap(a,k),kthDistinct(a,k)};
            for (String value : answers)
                if (!value.equals(expected[i])) throw new AssertionError(Arrays.toString(answers));
            if (!Arrays.equals(a, original)) throw new AssertionError("Input modified");
            System.out.println("Test " + (i + 1) + ": PASS");
        }
    }
}
