package _02_strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** LeetCode 242: Valid Anagram (lowercase English letters). */
public class LC0242_ValidAnagram {

    // Approach 1: Brute force | O(n^2) time, O(n) space.
    public static boolean bruteForce(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        boolean[] visited = new boolean[t.length()];

        for (int i = 0; i < s.length(); i++) {
            boolean found = false;
            for (int j = 0; j < t.length(); j++) {
                // Match each character at most once.
                if (s.charAt(i) == t.charAt(j) && !visited[j]) {
                    visited[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    // Approach 2: Sorting | O(n log n) time, O(n) space.
    public static boolean sortingApproach(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }

    // Approach 3: Two HashMaps | O(n) expected time, O(1) space for 26 letters.
    public static boolean twoHashMaps(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }
        return map1.equals(map2);
    }

    // Approach 4: Single HashMap | O(n) expected time, O(1) space for 26 letters.
    public static boolean singleHashMap(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();

        // Increment frequencies for s.
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Decrement frequencies for t.
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) - 1);
        }

        for (int count : map.values()) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    // Approach 5: Frequency array | O(n) time, O(1) space.
    public static boolean frequencyArray(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] frequency = new int[26];

        for (int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < t.length(); i++) {
            frequency[t.charAt(i) - 'a']--;
        }
        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    // Optimal variant: single traversal | O(n) time, O(1) space.
    public static boolean optimalApproach(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] frequency = new int[26];

        // Balance both strings in one loop.
        for (int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i) - 'a']++;
            frequency[t.charAt(i) - 'a']--;
        }
        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    private static void check(String approach, boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        String[][] inputs = {{"anagram", "nagaram"}, {"rat", "car"}, {"a", "a"},
                {"ab", "abc"}, {"aab", "abb"}, {"listen", "silent"}, {"aaaa", "aaaa"}};
        boolean[] expected = {true, false, true, false, false, true, true};

        for (int i = 0; i < inputs.length; i++) {
            String s = inputs[i][0];
            String t = inputs[i][1];
            System.out.println("\nTest " + (i + 1) + ": s = " + s + ", t = " + t);
            check("Brute force", bruteForce(s, t), expected[i]);
            check("Sorting", sortingApproach(s, t), expected[i]);
            check("Two HashMaps", twoHashMaps(s, t), expected[i]);
            check("Single HashMap", singleHashMap(s, t), expected[i]);
            check("Frequency array", frequencyArray(s, t), expected[i]);
            check("Optimal single traversal", optimalApproach(s, t), expected[i]);
        }
        System.out.println("\nAll 42 checks passed.");
    }
}
