package _17_dynamicprogramming;

import java.util.*;

/** LeetCode 139: Determine whether a string can be segmented into dictionary words. */
public class _11_WordBreak {

    // N = input length, D = number of dictionary words,
    // K = maximum relevant word length, L = total dictionary character count.

    public static boolean bruteForce(String s, List<String> wordDict) {
        // Approach 1 — Brute Force Using Recursion
        return solve(s, wordDict, 0);
    }

    private static boolean solve(String s, List<String> wordDict, int start) {
        // The entire string has been successfully segmented.
        if (start == s.length()) return true;

        // Try every possible prefix.
        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (wordDict.contains(word) && solve(s, wordDict, end)) {
                return true;
            }
        }
        return false;
    }
    // TC: O(2^N * N * (D+1)) upper bound.
    // Auxiliary SC: O(N^2) conservative bound including substrings and stack.

    public static boolean memoization(String s, List<String> wordDict) {
        // Approach 2 — Recursion + Memoization Using HashSet and 1D DP Array
        Set<String> set = new HashSet<>(wordDict);
        int[] dp = new int[s.length()];
        Arrays.fill(dp, -1);
        return solveMemo(s, set, 0, dp);
    }

    private static boolean solveMemo(String s, Set<String> set, int start, int[] dp) {
        if (start == s.length()) return true;
        if (dp[start] != -1) return dp[start] == 1;

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (set.contains(word) && solveMemo(s, set, end, dp)) {
                // Cache successful segmentation.
                dp[start] = 1;
                return true;
            }
        }

        // Cache unsuccessful segmentation.
        dp[start] = 0;
        return false;
    }
    // TC: O(N^3 + L) with average-case HashSet lookup and Java substring hashing.
    // Auxiliary SC: O(N^2 + D) conservative bound including recursive substrings.

    public static boolean tabulation(String s, List<String> wordDict) {
        // Approach 3 — Bottom-Up DP Using Boolean Array + HashSet
        int n = s.length();
        Set<String> set = new HashSet<>(wordDict);
        boolean[] dp = new boolean[n + 1];

        // Empty prefix is always valid.
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                // Valid earlier prefix plus a dictionary word.
                if (dp[j] && set.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }
    // TC: O(N^3 + L), Auxiliary SC: O(N + D + 1).

    public static boolean optimizedDP(String s, List<String> wordDict) {
        // Approach 4 — Optimized DP Using Maximum Dictionary Word Length
        int n = s.length();
        Set<String> set = new HashSet<>(wordDict);

        int maxLen = 0;
        for (String word : wordDict) maxLen = Math.max(maxLen, word.length());
        maxLen = Math.min(maxLen, n);

        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            // Ignore candidate words longer than the maximum dictionary word.
            for (int j = Math.max(0, i - maxLen); j < i; j++) {
                if (dp[j] && set.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }
    // TC: O(N*K^2 + L + N + D), Auxiliary SC: O(N + D + 1).
    // For non-empty dictionary words and positive K: O(N*K^2 + L).

    public static boolean optimizedDPBackward(String s, List<String> wordDict) {
        // Approach 4 (Variant) — Optimized DP Using Backward Traversal

        // Populate the HashSet with dictionary words.
        Set<String> wordSet = new HashSet<>(wordDict);

        // Find maximum dictionary word length.
        int maxLen = 0;
        for (String word : wordDict) {
            maxLen = Math.max(maxLen, word.length());
        }

        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        // Traverse prefixes and try shorter words first.
        for (int i = 1; i <= n; i++) {
            for (int j = i - 1; j >= Math.max(0, i - maxLen); j--) {
                // Check valid prefix and dictionary word.
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }
    // TC: O(N*K^2 + L + N + D), Auxiliary SC: O(N + D + 1).
    // For non-empty dictionary words and positive K: O(N*K^2 + L).

    public static boolean bfs(String s, List<String> wordDict) {
        // Approach 5 — Breadth-First Search Using Queue + HashSet
        int n = s.length();
        Set<String> set = new HashSet<>(wordDict);
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[n + 1];

        // Each index is a graph node.
        queue.offer(0);
        visited[0] = true;

        while (!queue.isEmpty()) {
            int start = queue.poll();
            if (start == n) return true;

            // Follow edges corresponding to valid dictionary words.
            for (int end = start + 1; end <= n; end++) {
                if (!visited[end] && set.contains(s.substring(start, end))) {
                    queue.offer(end);
                    visited[end] = true;
                }
            }
        }
        return false;
    }
    // TC: O(N^3 + L), Auxiliary SC: O(N + D + 1).

    private static class TrieNode {
        // LeetCode 139 restricts strings to lowercase English letters.
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }

    public static boolean trieDP(String s, List<String> wordDict) {
        // Approach 6 — Trie + Dynamic Programming
        int n = s.length();
        TrieNode root = new TrieNode();

        // Build dictionary Trie.
        for (String word : wordDict) insert(root, word);

        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for (int i = 0; i < n; i++) {
            // Only start from a valid prefix.
            if (!dp[i]) continue;
            TrieNode node = root;

            // Search characters directly instead of creating substrings.
            for (int j = i; j < n; j++) {
                int index = s.charAt(j) - 'a';
                if (node.children[index] == null) break;
                node = node.children[index];

                // Complete word creates another reachable index.
                if (node.isEnd) dp[j + 1] = true;
            }
        }
        return dp[n];
    }

    private static void insert(TrieNode root, String word) {
        TrieNode node = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (node.children[index] == null) {
                node.children[index] = new TrieNode();
            }
            node = node.children[index];
        }
        node.isEnd = true;
    }
    // TC: O(N*(K+1) + L + D), Auxiliary SC: O(N + L + 1).
    // With non-empty dictionary words and positive K: O(N*K + L) time.

    private static void check(String approach, boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        String[] inputs = {
                "leetcode", "applepenapple", "catsandog", "cars",
                "aaaab", "aaaa", "", "a", "a", "catsanddog", "abc"
        };
        List<List<String>> dictionaries = List.of(
                List.of("leet", "code"), List.of("apple", "pen"),
                List.of("cats", "dog", "sand", "and", "cat"),
                List.of("car", "ca", "rs"), List.of("a", "aa"),
                List.of("a", "aa"), List.of("cat"), List.of("a"),
                List.of("b"), List.of("cats", "cat", "sand", "and", "dog"),
                List.of()
        );
        boolean[] expected = {
                true, true, false, true, false, true, true, true, false, true, false
        };

        for (int i = 0; i < inputs.length; i++) {
            String s = inputs[i];
            List<String> words = dictionaries.get(i);
            System.out.println("\nInput: " + s + " | " + words);
            check("Brute force", bruteForce(s, words), expected[i]);
            check("Memoization", memoization(s, words), expected[i]);
            check("Bottom-up DP", tabulation(s, words), expected[i]);
            check("Optimized DP", optimizedDP(s, words), expected[i]);
            check("Optimized DP backward", optimizedDPBackward(s, words), expected[i]);
            check("BFS", bfs(s, words), expected[i]);
            check("Trie + DP", trieDP(s, words), expected[i]);
        }

        // Stress the overlapping-prefix cases without exponential recursion.
        String difficult = "a".repeat(299) + "b";
        List<String> words = List.of("a", "aa", "aaa", "aaaa", "aaaaa");
        check("Large memoization", memoization(difficult, words), false);
        check("Large tabulation", tabulation(difficult, words), false);
        check("Large optimized DP", optimizedDP(difficult, words), false);
        check("Large optimized DP backward", optimizedDPBackward(difficult, words), false);
        check("Large BFS", bfs(difficult, words), false);
        check("Large Trie + DP", trieDP(difficult, words), false);
    }
}
