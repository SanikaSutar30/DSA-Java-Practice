package _12_stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Stack;

/** LeetCode 503: Next Greater Element II (circular array). */
public class _2_NextGreaterElementII {

    // Approach 1 — Brute Force (Circular Traversal)
    public static int[] bruteForce(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        // Search the next n - 1 elements for every index.
        for (int i = 0; i < n; i++) {
            result[i] = -1;
            for (int j = 1; j < n; j++) {
                // Calculate circular index.
                int index = (i + j) % n;

                // Stop at the first strictly greater element.
                if (nums[index] > nums[i]) {
                    result[i] = nums[index];
                    break;
                }
            }
        }
        return result;
    }
    // TC: O(N^2), Auxiliary SC: O(1), Output SC: O(N).

    // Approach 2 — Using Monotonic Stack (Right to Left)
    public static int[] rightToLeft(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();

        // Traverse twice to simulate a circular array.
        for (int i = 2 * n - 1; i >= 0; i--) {
            int index = i % n;

            // Remove smaller or equal values.
            while (!stack.isEmpty() && stack.peek() <= nums[index]) {
                stack.pop();
            }

            // Store answers only for original indices.
            if (i < n) {
                result[index] = stack.isEmpty() ? -1 : stack.peek();
            }

            // Push current value.
            stack.push(nums[index]);
        }
        return result;
    }
    // TC: O(N), Auxiliary SC: O(N), Output SC: O(N).

    // Approach 3 — Using Monotonic Stack (Left to Right)
    public static int[] leftToRight(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);

        // Stack stores unresolved indices.
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < 2 * n; i++) {
            int index = i % n;

            // Resolve indices whose next greater element is found.
            while (!stack.isEmpty() && nums[stack.peek()] < nums[index]) {
                result[stack.pop()] = nums[index];
            }

            // Push indices only during the first traversal.
            if (i < n) {
                stack.push(index);
            }
        }
        return result;
    }
    // TC: O(N), Auxiliary SC: O(N), Output SC: O(N).

    // Approach 4 — Using ArrayDeque as Monotonic Stack
    public static int[] arrayDeque(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        // Traverse twice from right to left.
        for (int i = 2 * n - 1; i >= 0; i--) {
            int index = i % n;

            // Remove smaller or equal values.
            while (!stack.isEmpty() && stack.peek() <= nums[index]) {
                stack.pop();
            }

            // Store answer for the original index.
            if (i < n) {
                result[index] = stack.isEmpty() ? -1 : stack.peek();
            }

            stack.push(nums[index]);
        }
        return result;
    }
    // TC: O(N), Auxiliary SC: O(N), Output SC: O(N).

    // Approach 5 — Using Custom Integer Array as Stack
    public static int[] customStack(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);

        // Create custom stack to store indices.
        int[] stack = new int[n];
        int top = -1;

        // Traverse twice to handle circular array.
        for (int i = 0; i < 2 * n; i++) {
            int index = i % n;

            // Pop indices and assign their next greater elements.
            while (top != -1 && nums[stack[top]] < nums[index]) {
                result[stack[top--]] = nums[index];
            }

            // Push each original index only once.
            if (i < n) {
                stack[++top] = index;
            }
        }
        return result;
    }
    // TC: O(N), Auxiliary SC: O(N), Output SC: O(N).

    private static void check(String approach, int[] actual, int[] expected) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(approach + ": expected "
                    + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
        System.out.println(approach + ": " + Arrays.toString(actual) + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {1, 2, 1}, {1, 2, 3, 4, 3}, {4, 5, 2, 10},
                {1, 2, 3, 4}, {4, 3, 2, 1}, {2, 2, 2},
                {5}, {-3, -2, -5}, {3, 1, 3, 2},
                {Integer.MIN_VALUE, Integer.MAX_VALUE}, {}
        };
        int[][] expected = {
                {2, -1, 2}, {2, 3, 4, -1, 4}, {5, 10, 10, -1},
                {2, 3, 4, -1}, {-1, 4, 4, 4}, {-1, -1, -1},
                {-1}, {-2, -1, -3}, {-1, 3, -1, 3},
                {Integer.MAX_VALUE, -1}, {}
        };

        // Compare all five approaches on sample inputs and edge cases.
        for (int i = 0; i < inputs.length; i++) {
            int[] nums = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(nums));
            check("Brute force", bruteForce(nums), expected[i]);
            check("Right-to-left stack", rightToLeft(nums), expected[i]);
            check("Left-to-right stack", leftToRight(nums), expected[i]);
            check("ArrayDeque", arrayDeque(nums), expected[i]);
            check("Custom stack", customStack(nums), expected[i]);
        }

        // Large identical array: test only the linear-time approaches.
        int[] large = new int[10000];
        int[] expectedLarge = new int[large.length];
        Arrays.fill(expectedLarge, -1);
        check("Large right-to-left", rightToLeft(large), expectedLarge);
        check("Large left-to-right", leftToRight(large), expectedLarge);
        check("Large ArrayDeque", arrayDeque(large), expectedLarge);
        check("Large custom stack", customStack(large), expectedLarge);

        System.out.println("\nAll 59 checks passed.");
    }
}
