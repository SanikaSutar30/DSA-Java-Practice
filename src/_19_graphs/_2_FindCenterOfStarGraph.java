package _19_graphs;

import java.util.*;

/** LeetCode 1791: Find Center of Star Graph. Assumes a valid star with n >= 3. */
public class _2_FindCenterOfStarGraph {
    // Approach 1: Brute force degree counting. TC O(n^2), SC O(1).
    public static int bruteForce(int[][] edges) {
        int n = edges.length + 1;
        for (int node = 1; node <= n; node++) {
            int degree = 0;
            for (int[] edge : edges)
                if (edge[0] == node || edge[1] == node) degree++;
            if (degree == n - 1) return node;
        }
        return -1;
    }

    // Approach 2: Frequency array. TC O(n), SC O(n).
    public static int frequencyArray(int[][] edges) {
        int[] degree = new int[edges.length + 2];
        for (int[] edge : edges) {
            degree[edge[0]]++;
            degree[edge[1]]++;
        }
        for (int i = 1; i < degree.length; i++)
            if (degree[i] == edges.length) return i;
        return -1;
    }

    // Approach 3: HashMap degree counting. TC O(n) expected, SC O(n).
    public static int hashMap(int[][] edges) {
        Map<Integer, Integer> degree = new HashMap<>();
        for (int[] edge : edges)
            for (int node : edge) degree.merge(node, 1, Integer::sum);
        for (Map.Entry<Integer, Integer> e : degree.entrySet())
            if (e.getValue() == edges.length) return e.getKey();
        return -1;
    }

    // Approach 4: HashSet early return. TC O(1), SC O(1) for a valid star.
    public static int hashSet(int[][] edges) {
        Set<Integer> seen = new HashSet<>();
        for (int[] edge : edges) {
            if (!seen.add(edge[0])) return edge[0];
            if (!seen.add(edge[1])) return edge[1];
        }
        return -1;
    }

    // Approach 5: Adjacency list. TC O(n), SC O(n).
    public static int adjacencyList(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= edges.length + 1; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        for (int i = 1; i < graph.size(); i++)
            if (graph.get(i).size() == edges.length) return i;
        return -1;
    }

    // Approach 6: Compare first two edges (optimal). TC O(1), SC O(1).
    public static int findCenter(int[][] edges) {
        int a = edges[0][0], b = edges[0][1];
        return a == edges[1][0] || a == edges[1][1] ? a : b;
    }

    public static void main(String[] args) {
        int[][][] inputs = {{{1,2},{2,3},{4,2}}, {{1,2},{5,1},{1,3},{1,4}},
                {{2,1},{3,1}}, {{3,1},{3,2},{3,4}}};
        int[] expected = {2,1,1,3};
        for (int i = 0; i < inputs.length; i++) {
            int[][] a = inputs[i];
            int[] answers = {bruteForce(a),frequencyArray(a),hashMap(a),
                    hashSet(a),adjacencyList(a),findCenter(a)};
            for (int value : answers)
                if (value != expected[i]) throw new AssertionError(Arrays.toString(answers));
            System.out.println("Test " + (i + 1) + ": PASS");
        }
    }
}
