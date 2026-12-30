package _17_dynamicprogramming;

import java.util.*;

/** LeetCode 673: Count strictly increasing subsequences of maximum length. */
public class _9_NumberOfLongestIncreasingSubsequences {

    private record State(int length, int count) {}
    private static final State EMPTY = new State(0, 0);

    // The final answer fits int. Saturate irrelevant intermediate counts
    // so that even very numerous shorter subsequences cannot overflow.
    private static int addCounts(int a, int b) {
        return (int) Math.min(Integer.MAX_VALUE, (long) a + b);
    }

    private static State merge(State a, State b) {
        if (a.length > b.length) return a;
        if (b.length > a.length) return b;
        return new State(a.length, addCounts(a.count, b.count));
    }

    public static int bruteForce(int[] nums) {
        // Approach 1 — Generate All Subsequences
        if (nums.length == 0) return 0;
        int[] best = new int[2];
        generate(nums, 0, new ArrayList<>(), best);
        return best[1];
    }

    private static void generate(int[] nums, int i, List<Integer> current, int[] best) {
        if (i == nums.length) {
            // Validate the generated subsequence.
            for (int j = 1; j < current.size(); j++) {
                if (current.get(j) <= current.get(j - 1)) return;
            }
            record(current.size(), best);
            return;
        }
        // Pick, backtrack, and skip the current element.
        current.add(nums[i]);
        generate(nums, i + 1, current, best);
        current.remove(current.size() - 1);
        generate(nums, i + 1, current, best);
    }
    // TC: O(N * 2^N), Auxiliary SC: O(N).

    private static void record(int length, int[] best) {
        if (length > best[0]) {
            best[0] = length;
            best[1] = 1;
        } else if (length == best[0]) {
            best[1] = addCounts(best[1], 1);
        }
    }

    public static int recursion(int[] nums) {
        // Approach 2 — Pick / Not Pick Recursion
        if (nums.length == 0) return 0;
        int[] best = new int[2];
        pickSkip(nums, 0, -1, 0, best);
        return best[1];
    }

    private static void pickSkip(int[] nums, int i, int prev, int length, int[] best) {
        if (i == nums.length) {
            record(length, best);
            return;
        }
        // Pick only when the sequence remains strictly increasing.
        if (prev == -1 || nums[i] > nums[prev]) {
            pickSkip(nums, i + 1, i, length + 1, best);
        }
        // Skip the current element.
        pickSkip(nums, i + 1, prev, length, best);
    }
    // TC: O(2^N), Auxiliary SC: O(N).

    public static int memoization(int[] nums) {
        // Approach 3 — Recursion + 2D Memoization
        if (nums.length == 0) return 0;
        State[][] memo = new State[nums.length][nums.length + 1];
        return solveMemo(nums, 0, -1, memo).count;
    }

    private static State solveMemo(int[] nums, int i, int prev, State[][] memo) {
        // One way to extend a sequence by zero further elements.
        if (i == nums.length) return new State(0, 1);
        if (memo[i][prev + 1] != null) return memo[i][prev + 1];

        // Skip the current element.
        State best = solveMemo(nums, i + 1, prev, memo);

        // Compare the pick choice if allowed.
        if (prev == -1 || nums[i] > nums[prev]) {
            State pick = solveMemo(nums, i + 1, i, memo);
            best = merge(best, new State(pick.length + 1, pick.count));
        }
        return memo[i][prev + 1] = best;
    }
    // TC: O(N^2), Auxiliary SC: O(N^2) including recursion stack.

    public static int dynamicProgramming(int[] nums) {
        // Approach 4 — Dynamic Programming Using Length and Count Arrays
        int n = nums.length;
        int[] len = new int[n];
        int[] count = new int[n];
        Arrays.fill(len, 1);
        Arrays.fill(count, 1);
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    if (len[j] + 1 > len[i]) {
                        // Longer subsequence: replace the count.
                        len[i] = len[j] + 1;
                        count[i] = count[j];
                    } else if (len[j] + 1 == len[i]) {
                        // Equal length: add the count.
                        count[i] = addCounts(count[i], count[j]);
                    }
                }
            }
            maxLen = Math.max(maxLen, len[i]);
        }

        int result = 0;
        for (int i = 0; i < n; i++) {
            if (len[i] == maxLen) result = addCounts(result, count[i]);
        }
        return result;
    }
    // TC: O(N^2), Auxiliary SC: O(N).

    private static Map<Integer, Integer> compress(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        Map<Integer, Integer> rank = new HashMap<>();
        for (int num : sorted) {
            if (!rank.containsKey(num)) rank.put(num, rank.size() + 1);
        }
        return rank;
    }

    public static int segmentTree(int[] nums) {
        // Approach 5 — Segment Tree + Coordinate Compression
        if (nums.length == 0) return 0;
        Map<Integer, Integer> rank = compress(nums);
        int size = rank.size();
        State[] tree = new State[4 * size];
        Arrays.fill(tree, EMPTY);

        for (int num : nums) {
            int r = rank.get(num);
            // Query ranks strictly smaller than the current rank.
            State best = query(tree, 1, 1, size, 1, r - 1);
            State next = new State(best.length + 1, best.length == 0 ? 1 : best.count);
            update(tree, 1, 1, size, r, next);
        }
        return tree[1].count;
    }

    private static State query(State[] tree, int node, int left, int right,
                               int qLeft, int qRight) {
        if (qLeft > qRight || qRight < left || qLeft > right) return EMPTY;
        if (qLeft <= left && right <= qRight) return tree[node];

        int mid = left + (right - left) / 2;
        return merge(query(tree, 2 * node, left, mid, qLeft, qRight),
                query(tree, 2 * node + 1, mid + 1, right, qLeft, qRight));
    }

    private static void update(State[] tree, int node, int left, int right,
                               int index, State value) {
        if (left == right) {
            tree[node] = merge(tree[node], value);
            return;
        }
        int mid = left + (right - left) / 2;
        if (index <= mid) update(tree, 2 * node, left, mid, index, value);
        else update(tree, 2 * node + 1, mid + 1, right, index, value);

        // Merge the results of the two child ranges.
        tree[node] = merge(tree[2 * node], tree[2 * node + 1]);
    }
    // TC: O(N log N), Auxiliary SC: O(N).

    public static int fenwickTree(int[] nums) {
        // Approach 6 — Fenwick Tree + Coordinate Compression
        if (nums.length == 0) return 0;
        Map<Integer, Integer> rank = compress(nums);
        int size = rank.size();
        State[] tree = new State[size + 1];
        Arrays.fill(tree, EMPTY);

        for (int num : nums) {
            int r = rank.get(num);
            State best = fenwickQuery(tree, r - 1);
            State next = new State(best.length + 1, best.length == 0 ? 1 : best.count);
            // Update all responsible Fenwick nodes.
            for (int index = r; index <= size; index += index & -index) {
                tree[index] = merge(tree[index], next);
            }
        }
        return fenwickQuery(tree, size).count;
    }

    private static State fenwickQuery(State[] tree, int index) {
        State best = EMPTY;
        // Merge disjoint ranges covering the prefix.
        while (index > 0) {
            best = merge(best, tree[index]);
            index -= index & -index;
        }
        return best;
    }
    // TC: O(N log N), Auxiliary SC: O(N).

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {1, 3, 5, 4, 7}, {2, 2, 2, 2, 2}, {1, 3, 2},
                {5, 4, 3, 2, 1}, {1, 2, 3, 4, 5}, {-5, -3, -4, -2, -1},
                {1, 2, 2, 3}, {1, 2, 4, 3, 5, 4, 7, 2}, {7}, {}
        };
        int[] expected = {2, 5, 2, 5, 1, 2, 2, 3, 1, 0};
        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nInput: " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            check("Recursion", recursion(nums), expected[i]);
            check("Memoization", memoization(nums), expected[i]);
            check("1D DP", dynamicProgramming(nums), expected[i]);
            check("Segment Tree", segmentTree(nums), expected[i]);
            check("Fenwick Tree", fenwickTree(nums), expected[i]);
        }

        // Large case: repeated values are distinct index-based subsequences.
        int[] equal = new int[2000];
        Arrays.fill(equal, 5);
        check("Large 1D DP", dynamicProgramming(equal), 2000);
        check("Large Segment Tree", segmentTree(equal), 2000);
        check("Large Fenwick Tree", fenwickTree(equal), 2000);
    }
}
