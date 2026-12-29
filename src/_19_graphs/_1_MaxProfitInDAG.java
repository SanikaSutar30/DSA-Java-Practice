package _19_graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * Practice: Maximum vertex-profit path in a directed acyclic graph.
 * A nonempty path may start/end anywhere. Each vertex contributes its
 * profit once; negative profits are allowed. This is not the problem
 * of maximizing position-weighted profit over a valid topological order.
 * Assumes n >= 1, zero-based vertices and a valid DAG.
 */
public class _1_MaxProfitInDAG {

    private static List<List<Integer>> buildGraph(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) graph.get(edge[0]).add(edge[1]);
        return graph;
    }

    // Approach 1: Brute force DFS from every vertex (small DAGs only).
    // TC: exponential in V in worst case (O(V * 2^V) loose bound for simple DAGs).
    // SC: O(V + E) including graph and recursion stack.
    public static long bruteForce(int n, int[][] edges, int[] profit) {
        List<List<Integer>> graph = buildGraph(n, edges);
        long best = Long.MIN_VALUE;
        for (int u = 0; u < n; u++) {
            best = Math.max(best, dfsBrute(u, graph, profit));
        }
        return best;
    }

    private static long dfsBrute(int u, List<List<Integer>> graph, int[] profit) {
        // Stop at u if every extension is unprofitable.
        long best = profit[u];
        for (int v : graph.get(u)) {
            best = Math.max(best, profit[u] + dfsBrute(v, graph, profit));
        }
        return best;
    }

    // Approach 2: DFS + memoization of maximum profit starting at each vertex.
    // TC: O(V + E), SC: O(V + E).
    public static long memoization(int n, int[][] edges, int[] profit) {
        List<List<Integer>> graph = buildGraph(n, edges);
        long[] memo = new long[n];
        boolean[] computed = new boolean[n];
        long best = Long.MIN_VALUE;
        for (int u = 0; u < n; u++) {
            best = Math.max(best, dfsMemo(u, graph, profit, memo, computed));
        }
        return best;
    }

    private static long dfsMemo(int u, List<List<Integer>> graph, int[] profit,
                                long[] memo, boolean[] computed) {
        if (computed[u]) return memo[u];
        long best = profit[u];
        for (int v : graph.get(u)) {
            best = Math.max(best, profit[u] + dfsMemo(v, graph, profit, memo, computed));
        }
        computed[u] = true;
        return memo[u] = best;
    }

    // Approach 3: DFS topological sorting + forward DP.
    // TC: O(V + E), SC: O(V + E).
    public static long dfsTopologicalDP(int n, int[][] edges, int[] profit) {
        List<List<Integer>> graph = buildGraph(n, edges);
        boolean[] visited = new boolean[n];
        Deque<Integer> order = new ArrayDeque<>();
        for (int u = 0; u < n; u++) {
            if (!visited[u]) topologicalDFS(u, graph, visited, order);
        }
        long[] dp = new long[n];
        for (int u = 0; u < n; u++) dp[u] = profit[u];
        long best = Long.MIN_VALUE;
        while (!order.isEmpty()) {
            int u = order.pop();
            best = Math.max(best, dp[u]);
            for (int v : graph.get(u)) {
                dp[v] = Math.max(dp[v], dp[u] + profit[v]);
            }
        }
        return best;
    }

    private static void topologicalDFS(int u, List<List<Integer>> graph,
                                       boolean[] visited, Deque<Integer> order) {
        visited[u] = true;
        for (int v : graph.get(u)) {
            if (!visited[v]) topologicalDFS(v, graph, visited, order);
        }
        order.push(u);
    }

    // Approach 4: Kahn's topological sorting + DP (recommended, iterative).
    // TC: O(V + E), SC: O(V + E), or O(V) excluding adjacency list.
    public static long kahnDP(int n, int[][] edges, int[] profit) {
        List<List<Integer>> graph = buildGraph(n, edges);
        int[] indegree = new int[n];
        for (int[] edge : edges) indegree[edge[1]]++;

        long[] dp = new long[n];
        Queue<Integer> queue = new ArrayDeque<>();
        for (int u = 0; u < n; u++) {
            dp[u] = profit[u]; // Allow a new path to start at every vertex.
            if (indegree[u] == 0) queue.offer(u);
        }

        long best = Long.MIN_VALUE;
        int processed = 0;
        while (!queue.isEmpty()) {
            int u = queue.remove();
            processed++;
            best = Math.max(best, dp[u]);
            for (int v : graph.get(u)) {
                dp[v] = Math.max(dp[v], dp[u] + profit[v]);
                if (--indegree[v] == 0) queue.offer(v);
            }
        }
        if (processed != n) throw new IllegalArgumentException("Graph is not a DAG");
        return best;
    }

    private static void check(String name, long actual, long expected) {
        if (actual != expected) throw new AssertionError(name + ": expected "
                + expected + ", got " + actual);
        System.out.println(name + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] profits = {{10,20,5,30,15}, {-5,-2,-8}, {-10,5,6},
                {5,-100,4}, {7}, {1,9,10}, {Integer.MAX_VALUE,Integer.MAX_VALUE}};
        int[][][] edges = {{{0,1},{0,2},{1,3},{2,3},{3,4}}, {{0,1},{1,2}},
                {{0,1},{1,2}}, {{0,1},{1,2}}, {}, {{1,2}}, {{0,1}}};
        long[] expected = {75,-2,11,5,7,19,4294967294L};
        for (int i = 0; i < profits.length; i++) {
            int n = profits[i].length;
            System.out.println("\nTest " + (i+1));
            check("Brute DFS", bruteForce(n, edges[i], profits[i]), expected[i]);
            check("Memoization", memoization(n, edges[i], profits[i]), expected[i]);
            check("DFS topological DP", dfsTopologicalDP(n, edges[i], profits[i]), expected[i]);
            check("Kahn DP", kahnDP(n, edges[i], profits[i]), expected[i]);
        }
        int n = 10000;
        int[] profit = new int[n];
        Arrays.fill(profit, 1);
        int[][] chain = new int[n-1][2];
        for (int i = 0; i < n-1; i++) { chain[i][0] = i; chain[i][1] = i+1; }
        check("Long chain - Kahn DP", kahnDP(n, chain, profit), n);
        System.out.println("\nAll 29 checks passed.");
    }
}
