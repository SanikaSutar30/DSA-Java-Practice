package _01_arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** LeetCode 128: Longest Consecutive Sequence. */
public class _18_LongestConsecutiveSequence {

    // Approach 1: Brute force + linear search | O(N^3) time, O(1) space.
    public static int bruteForce(int[] nums) {
        int longest = 0;
        for (int num : nums) {
            int current = num;
            int count = 1;
            // Prevent integer wraparound when checking the next number.
            while (current != Integer.MAX_VALUE && linearSearch(nums, current + 1)) {
                current++;
                count++;
            }
            longest = Math.max(longest, count);
        }
        return longest;
    }

    private static boolean linearSearch(int[] nums, int target) {
        for (int num : nums) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }

    // Approach 2: Sorting | O(N log N) time, sort-dependent auxiliary space.
    // Modifies the input. Does not meet the required linear time.
    public static int sorting(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Arrays.sort(nums);
        int count = 1;
        int longest = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                continue;
            }
            if ((long) nums[i] - nums[i - 1] == 1) {
                count++;
            } else {
                count = 1;
            }
            longest = Math.max(longest, count);
        }
        return longest;
    }

    // Approach 3a: Sorting + custom binary search | O(N^2 log N) worst-case time.
    // Sort-dependent auxiliary space; modifies the input.
    public static int sortingBinarySearch(int[] nums) {
        Arrays.sort(nums);
        int longest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int current = nums[i];
            int count = 1;
            while (current != Integer.MAX_VALUE && binarySearch(nums, current + 1)) {
                current++;
                count++;
            }
            longest = Math.max(longest, count);
        }
        return longest;
    }

    private static boolean binarySearch(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return true;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }

    // Approach 3b: Sorting + built-in binary search | O(N^2 log N) time.
    // Sort-dependent auxiliary space; modifies the input.
    public static int sortingBuiltinBinarySearch(int[] nums) {
        Arrays.sort(nums);
        int longest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int current = nums[i];
            int count = 1;
            while (current != Integer.MAX_VALUE
                    && Arrays.binarySearch(nums, current + 1) >= 0) {
                current++;
                count++;
            }
            longest = Math.max(longest, count);
        }
        return longest;
    }

    // Approach 4: HashMap boundary lengths | O(N) expected time, O(N) space.
    // Only sequence boundaries need the latest full sequence length.
    public static int hashMapBoundary(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int longest = 0;
        for (int num : nums) {
            if (map.containsKey(num)) {
                continue;
            }

            int left = num == Integer.MIN_VALUE ? 0 : map.getOrDefault(num - 1, 0);
            int right = num == Integer.MAX_VALUE ? 0 : map.getOrDefault(num + 1, 0);
            int length = left + 1 + right;

            map.put(num, length);
            map.put(num - left, length);
            map.put(num + right, length);
            longest = Math.max(longest, length);
        }
        return longest;
    }

    // Approach 5: HashSet sequence starts (recommended).
    // O(N) expected time, O(N) space; does not modify the input.
    public static int hashSetApproach(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;
        // Traverse unique values, not the original array with duplicates.
        for (int num : set) {
            if (num == Integer.MIN_VALUE || !set.contains(num - 1)) {
                int current = num;
                int count = 1;
                while (current != Integer.MAX_VALUE && set.contains(current + 1)) {
                    current++;
                    count++;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }

    // Approach 6: Union Find | O(N * alpha(N)) amortized time, O(N) space.
    // Assumes average O(1) hashing; uses path compression and union by size.
    public static int unionFind(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Map<Integer, Integer> map = new HashMap<>();
        DisjointSet dsu = new DisjointSet(nums.length);
        for (int i = 0; i < nums.length; i++) {
            map.putIfAbsent(nums[i], i);
        }

        int longest = 1;
        for (int num : map.keySet()) {
            int index = map.get(num);
            if (num != Integer.MAX_VALUE && map.containsKey(num + 1)) {
                dsu.union(index, map.get(num + 1));
            }
            longest = Math.max(longest, dsu.size[dsu.find(index)]);
        }
        return longest;
    }

    private static class DisjointSet {
        private final int[] parent;
        private final int[] size;

        DisjointSet(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        // Path compression.
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        // Attach the smaller group to the larger group.
        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) {
                return;
            }
            if (size[rootX] < size[rootY]) {
                parent[rootX] = rootY;
                size[rootY] += size[rootX];
            } else {
                parent[rootY] = rootX;
                size[rootX] += size[rootY];
            }
        }
    }

    // Submission-style entry point.
    public static int longestConsecutive(int[] nums) {
        return hashSetApproach(nums);
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
            {100, 4, 200, 1, 3, 2},
            {0, 3, 7, 2, 5, 8, 4, 6, 0, 1},
            {1, 0, 1, 2},
            {-3, -2, -1, 0, 1},
            {1, 1, 1},
            {10, 20, 30},
            {},
            {5},
            {1, 2, 2, 3, 4},
            {5, 1, 2, 4, 3},
            {Integer.MIN_VALUE, Integer.MAX_VALUE},
            {Integer.MAX_VALUE - 1, Integer.MAX_VALUE, Integer.MIN_VALUE}
        };
        int[] expected = {4, 9, 3, 5, 1, 1, 0, 1, 4, 5, 1, 2};

        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            // Clone input for each sorting approach to preserve test independence.
            check("Sorting", sorting(nums.clone()), expected[i]);
            check("Custom binary search", sortingBinarySearch(nums.clone()), expected[i]);
            check("Built-in binary search", sortingBuiltinBinarySearch(nums.clone()), expected[i]);
            check("HashMap boundary", hashMapBoundary(nums), expected[i]);
            check("HashSet", hashSetApproach(nums), expected[i]);
            check("Union Find", unionFind(nums), expected[i]);
            check("Optimal entry point", longestConsecutive(nums), expected[i]);
        }
        System.out.println("\nAll 96 result checks passed.");
    }
}
