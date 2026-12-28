package _17_dynamicprogramming;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/** LeetCode 337: House Robber III (binary tree). */
public class _5_HouseRobberIII {

    // Local TreeNode definition for running the solutions outside LeetCode.
    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // n = number of nodes; h = tree height.
    // Approach 1: Brute force recursion (small trees only).
    // TC: O(2^n) loose upper bound, SC: O(h).
    public static int bruteForce(TreeNode root) {
        if (root == null) return 0;

        // Take current node: consider its grandchildren.
        int pick = root.val;
        if (root.left != null) {
            pick += bruteForce(root.left.left) + bruteForce(root.left.right);
        }
        if (root.right != null) {
            pick += bruteForce(root.right.left) + bruteForce(root.right.right);
        }

        // Skip current node: consider both child subtrees.
        int notPick = bruteForce(root.left) + bruteForce(root.right);
        return Math.max(pick, notPick);
    }

    // Approach 2: Recursion + HashMap memoization.
    // TC: O(n) expected, SC: O(n).
    public static int memoization(TreeNode root) {
        return solve(root, new HashMap<>());
    }

    private static int solve(TreeNode root, Map<TreeNode, Integer> dp) {
        if (root == null) return 0;
        if (dp.containsKey(root)) return dp.get(root);

        int pick = root.val;
        if (root.left != null) {
            pick += solve(root.left.left, dp) + solve(root.left.right, dp);
        }
        if (root.right != null) {
            pick += solve(root.right.left, dp) + solve(root.right.right, dp);
        }
        int notPick = solve(root.left, dp) + solve(root.right, dp);
        int result = Math.max(pick, notPick);
        dp.put(root, result);
        return result;
    }

    // Approach 3: Two-state memoization, storing {skip, take}.
    // TC: O(n) expected, SC: O(n).
    // This cache is redundant for an ordinary tree because each child is
    // visited once while computing both states. Included for comparison.
    public static int twoStateMemoization(TreeNode root) {
        int[] result = solveStates(root, new HashMap<>());
        return Math.max(result[0], result[1]);
    }

    private static int[] solveStates(TreeNode root, Map<TreeNode, int[]> dp) {
        if (root == null) return new int[]{0, 0};
        if (dp.containsKey(root)) return dp.get(root);

        int[] left = solveStates(root.left, dp);
        int[] right = solveStates(root.right, dp);

        int take = root.val + left[0] + right[0];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        int[] result = {skip, take};
        dp.put(root, result);
        return result;
    }

    // Approach 4: Recursive postorder DFS + tree DP (recommended).
    // TC: O(n), SC: O(h) auxiliary live space.
    public static int postorderDP(TreeNode root) {
        int[] result = dfs(root);
        return Math.max(result[0], result[1]);
    }

    private static int[] dfs(TreeNode root) {
        if (root == null) return new int[]{0, 0};

        int[] left = dfs(root.left);
        int[] right = dfs(root.right);

        // Taking the parent requires skipping both immediate children.
        int take = root.val + left[0] + right[0];
        // Skipping the parent permits the better state of each child.
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);

        return new int[]{skip, take};
    }

    // Approach 5: Iterative postorder + tree DP using two stacks.
    // TC: O(n) expected, SC: O(n). Avoids recursive stack overflow.
    public static int iterativePostorderDP(TreeNode root) {
        if (root == null) return 0;

        Deque<TreeNode> stack1 = new ArrayDeque<>();
        Deque<TreeNode> stack2 = new ArrayDeque<>();
        Map<TreeNode, int[]> dp = new HashMap<>();
        stack1.push(root);

        // Generate reverse postorder.
        while (!stack1.isEmpty()) {
            TreeNode node = stack1.pop();
            stack2.push(node);
            if (node.left != null) stack1.push(node.left);
            if (node.right != null) stack1.push(node.right);
        }

        int[] empty = {0, 0};
        while (!stack2.isEmpty()) {
            TreeNode node = stack2.pop();
            int[] left = dp.getOrDefault(node.left, empty);
            int[] right = dp.getOrDefault(node.right, empty);

            int take = node.val + left[0] + right[0];
            int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
            dp.put(node, new int[]{skip, take});
        }

        int[] result = dp.get(root);
        return Math.max(result[0], result[1]);
    }

    // Build a binary tree from level-order values (null = missing child).
    public static TreeNode buildTree(Integer... values) {
        if (values.length == 0 || values[0] == null) return null;

        TreeNode root = new TreeNode(values[0]);
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode node = queue.remove();
            if (values[i] != null) {
                node.left = new TreeNode(values[i]);
                queue.add(node.left);
            }
            i++;
            if (i < values.length) {
                if (values[i] != null) {
                    node.right = new TreeNode(values[i]);
                    queue.add(node.right);
                }
                i++;
            }
        }
        return root;
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected
                    + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        TreeNode[] inputs = {
                buildTree(3, 2, 3, null, 3, null, 1),
                buildTree(3, 4, 5, 1, 3, null, 1),
                buildTree(5),
                buildTree(0),
                buildTree(1, 2, 3),
                buildTree(4, 1, null, 2, null, 3),
                buildTree(3, 3, 3, 3, 3, 3, 3),
                buildTree(0, 0, 0),
                null
        };
        int[] expected = {7, 9, 5, 0, 5, 7, 15, 0, 0};

        for (int i = 0; i < inputs.length; i++) {
            TreeNode root = inputs[i];
            System.out.println("\nTest " + (i + 1));
            check("Brute force", bruteForce(root), expected[i]);
            check("HashMap memoization", memoization(root), expected[i]);
            check("Two-state memoization", twoStateMemoization(root), expected[i]);
            check("Postorder DP", postorderDP(root), expected[i]);
            check("Iterative postorder DP", iterativePostorderDP(root), expected[i]);
        }

        // Deep skewed tree: only run the iterative approach.
        TreeNode deep = null;
        for (int i = 0; i < 10000; i++) {
            deep = new TreeNode(1, deep, null);
        }
        check("Deep tree - iterative postorder", iterativePostorderDP(deep), 5000);

        System.out.println("\nAll 46 checks passed.");
    }
}
