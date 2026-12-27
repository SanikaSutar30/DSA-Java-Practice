package _01_arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 2956: Find Common Elements Between Two Arrays.
 * Count indices, not distinct values, in each array that have a match
 * in the other array. N and M denote the two array lengths.
 */
public class _13_FindCommonElementsBetweenTwoArrays {

    // Approach 1: Brute force | O(N * M) time, O(1) auxiliary space.
    public static int[] bruteForce(int[] nums1, int[] nums2) {
        int count1 = 0;
        int count2 = 0;

        for (int num1 : nums1) {
            for (int num2 : nums2) {
                if (num1 == num2) {
                    count1++;
                    // Count this index only once.
                    break;
                }
            }
        }

        for (int num2 : nums2) {
            for (int num1 : nums1) {
                if (num2 == num1) {
                    count2++;
                    break;
                }
            }
        }

        return new int[]{count1, count2};
    }

    // Approach 2: Sorting + Binary Search
    // Time: O((N + M) log(N + M))
    // Auxiliary space: O(1) excluding sorting space (implementation-dependent).
    // Modifies both input arrays.
    public static int[] sortingBinarySearchApproach(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int count1 = 0;
        int count2 = 0;

        for (int num : nums1) {
            if (binarySearch(nums2, num)) {
                count1++;
            }
        }

        for (int num : nums2) {
            if (binarySearch(nums1, num)) {
                count2++;
            }
        }

        return new int[]{count1, count2};
    }

    private static boolean binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return true;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }

    // Approach 2 variant: Built-in binary search; same complexity as above.
    // Modifies both input arrays.
    public static int[] builtInBinarySearchApproach(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int count1 = 0;
        int count2 = 0;

        for (int num : nums1) {
            if (Arrays.binarySearch(nums2, num) >= 0) {
                count1++;
            }
        }

        for (int num : nums2) {
            if (Arrays.binarySearch(nums1, num) >= 0) {
                count2++;
            }
        }

        return new int[]{count1, count2};
    }

    // Approach 3: Two HashMaps | O(N + M) expected time, O(N + M) auxiliary space.
    public static int[] hashMapApproach(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map1 = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();

        for (int num : nums1) {
            map1.put(num, map1.getOrDefault(num, 0) + 1);
        }

        for (int num : nums2) {
            map2.put(num, map2.getOrDefault(num, 0) + 1);
        }

        int count1 = 0;
        int count2 = 0;

        // Check every index in each original array.
        for (int num : nums1) {
            if (map2.containsKey(num)) {
                count1++;
            }
        }

        for (int num : nums2) {
            if (map1.containsKey(num)) {
                count2++;
            }
        }

        return new int[]{count1, count2};
    }

    // Approach 3 variant: Sum frequencies directly; same complexity as above.
    public static int[] hashMapFrequencyApproach(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map1 = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();

        for (int num : nums1) {
            map1.put(num, map1.getOrDefault(num, 0) + 1);
        }

        for (int num : nums2) {
            map2.put(num, map2.getOrDefault(num, 0) + 1);
        }

        int count1 = 0;
        int count2 = 0;

        // Only iterate distinct values and sum their complete frequencies.
        for (int key : map1.keySet()) {
            if (map2.containsKey(key)) {
                count1 += map1.get(key);
                count2 += map2.get(key);
            }
        }

        return new int[]{count1, count2};
    }

    // Approach 4: HashSet | O(N + M) expected time, O(N + M) auxiliary space.
    public static int[] hashSetApproach(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for (int num : nums1) {
            set1.add(num);
        }

        for (int num : nums2) {
            set2.add(num);
        }

        int count1 = 0;
        int count2 = 0;

        // Iterate the original arrays to count duplicates separately.
        for (int num : nums1) {
            if (set2.contains(num)) {
                count1++;
            }
        }

        for (int num : nums2) {
            if (set1.contains(num)) {
                count2++;
            }
        }

        return new int[]{count1, count2};
    }

    // Approach 5: Frequency Array (optimal for the given constraints).
    // Time: O(N + M + 100) = O(N + M)
    // Auxiliary space: O(1), since values are restricted to [1, 100].
    public static int[] frequencyArrayApproach(int[] nums1, int[] nums2) {
        int[] frequency1 = new int[101];
        int[] frequency2 = new int[101];

        for (int num : nums1) {
            frequency1[num]++;
        }

        for (int num : nums2) {
            frequency2[num]++;
        }

        int count1 = 0;
        int count2 = 0;

        for (int i = 1; i <= 100; i++) {
            if (frequency1[i] > 0 && frequency2[i] > 0) {
                count1 += frequency1[i];
                count2 += frequency2[i];
            }
        }

        return new int[]{count1, count2};
    }

    private static void check(String approach, int[] actual, int[] expected) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(approach + ": expected "
                    + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
        System.out.println(approach + ": " + Arrays.toString(actual) + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs1 = {{2, 3, 2}, {4, 3, 2, 3, 1}, {3, 4, 2, 3},
                {2}, {5, 5, 5}, {100, 1, 100}, {1}};
        int[][] inputs2 = {{1, 2}, {2, 2, 5, 2, 3, 6}, {1, 5},
                {2, 2, 2}, {5, 5}, {100, 1, 1}, {100}};
        int[][] expected = {{2, 1}, {3, 4}, {0, 0}, {1, 3}, {3, 2}, {3, 3}, {0, 0}};

        for (int i = 0; i < expected.length; i++) {
            int[] a = inputs1[i];
            int[] b = inputs2[i];
            System.out.println("\nTest " + (i + 1) + ": "
                    + Arrays.toString(a) + ", " + Arrays.toString(b));
            check("Brute force", bruteForce(a, b), expected[i]);
            check("Sorting + binary search",
                    sortingBinarySearchApproach(a.clone(), b.clone()), expected[i]);
            check("Built-in binary search",
                    builtInBinarySearchApproach(a.clone(), b.clone()), expected[i]);
            check("HashMap", hashMapApproach(a, b), expected[i]);
            check("HashMap frequency", hashMapFrequencyApproach(a, b), expected[i]);
            check("HashSet", hashSetApproach(a, b), expected[i]);
            check("Frequency array", frequencyArrayApproach(a, b), expected[i]);
        }

        System.out.println("\nAll 49 checks passed.");
    }
}
