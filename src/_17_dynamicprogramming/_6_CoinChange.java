package _17_dynamicprogramming;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/** LeetCode 322: Coin Change (unlimited coins of each denomination). */
public class _6_CoinChange {

    private static final int INF = 1_000_000_000;

    // n = number of denominations, A = target amount.
    // Assumes nonempty coins with positive values and A >= 0, as in LeetCode.
    private static int answer(int result) {
        return result >= INF ? -1 : result;
    }

    // Approach 1: Brute force recursion (try every coin).
    // TC: O((n + 1)^A) loose upper bound, SC: O(A + 1) recursion stack.
    // For small inputs only; repeated subproblems cause exponential work.
    public static int bruteForce(int[] coins, int amount) {
        return answer(solveBrute(coins, amount));
    }

    private static int solveBrute(int[] coins, int remaining) {
        if (remaining == 0) return 0;

        int best = INF;
        for (int coin : coins) {
            if (coin <= remaining) {
                int sub = solveBrute(coins, remaining - coin);
                if (sub < INF) {
                    best = Math.min(best, 1 + sub);
                }
            }
        }
        return best;
    }

    // Approach 2: Pick / not pick recursion (unbounded knapsack).
    // TC: O(2^(n + A)) loose upper bound, SC: O(n + A) recursion stack.
    public static int pickNotPick(int[] coins, int amount) {
        return answer(solvePick(coins, coins.length - 1, amount));
    }

    private static int solvePick(int[] coins, int i, int amount) {
        if (amount == 0) return 0;
        if (i == 0) {
            return amount % coins[0] == 0 ? amount / coins[0] : INF;
        }

        int notPick = solvePick(coins, i - 1, amount);
        int pick = INF;

        // Stay at the same index because a coin can be used repeatedly.
        if (coins[i] <= amount) {
            int sub = solvePick(coins, i, amount - coins[i]);
            if (sub < INF) pick = 1 + sub;
        }
        return Math.min(pick, notPick);
    }

    // Approach 3: Recursion + 1D memoization by remaining amount.
    // TC: O(n * (A + 1)), SC: O(A + 1), including recursion stack.
    public static int memoization1D(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        return answer(solveMemo1D(coins, amount, dp));
    }

    private static int solveMemo1D(int[] coins, int amount, int[] dp) {
        if (dp[amount] != -1) return dp[amount];

        int best = INF;
        for (int coin : coins) {
            if (coin <= amount) {
                int sub = solveMemo1D(coins, amount - coin, dp);
                if (sub < INF) best = Math.min(best, 1 + sub);
            }
        }
        return dp[amount] = best;
    }

    // Approach 4: Pick / not pick + 2D memoization.
    // TC: O(n * (A + 1)), SC: O(n * (A + 1)), including recursion stack.
    public static int memoization2D(int[] coins, int amount) {
        int[][] dp = new int[coins.length][amount + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        return answer(solveMemo2D(coins, coins.length - 1, amount, dp));
    }

    private static int solveMemo2D(int[] coins, int i, int amount, int[][] dp) {
        if (amount == 0) return 0;
        if (dp[i][amount] != -1) return dp[i][amount];

        if (i == 0) {
            return dp[i][amount] =
                    amount % coins[0] == 0 ? amount / coins[0] : INF;
        }

        int notPick = solveMemo2D(coins, i - 1, amount, dp);
        int pick = INF;
        if (coins[i] <= amount) {
            int sub = solveMemo2D(coins, i, amount - coins[i], dp);
            if (sub < INF) pick = 1 + sub;
        }
        return dp[i][amount] = Math.min(pick, notPick);
    }

    // Approach 5: Bottom-up 2D tabulation (unbounded knapsack).
    // TC: O(n * (A + 1)), SC: O(n * (A + 1)).
    public static int tabulation2D(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];

        // Base row: use only the first denomination.
        for (int a = 0; a <= amount; a++) {
            dp[0][a] = a % coins[0] == 0 ? a / coins[0] : INF;
        }

        for (int i = 1; i < n; i++) {
            for (int a = 0; a <= amount; a++) {
                int notPick = dp[i - 1][a];
                int pick = INF;

                // Use the same row and traverse amounts in increasing order.
                if (coins[i] <= a && dp[i][a - coins[i]] < INF) {
                    pick = 1 + dp[i][a - coins[i]];
                }
                dp[i][a] = Math.min(pick, notPick);
            }
        }
        return answer(dp[n - 1][amount]);
    }

    // Approach 6: Space-optimized 1D tabulation (recommended).
    // TC: O(n * (A + 1)), SC: O(A + 1).
    public static int spaceOptimizedDP(int[] coins, int amount) {
        int[] dp = new int[amount + 1];

        // Since all coins are positive, any valid answer is <= amount.
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int coin : coins) {
            // Increasing order allows unlimited use of the current coin.
            for (int a = coin; a <= amount; a++) {
                dp[a] = Math.min(dp[a], 1 + dp[a - coin]);
            }
        }
        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }

    // Approach 7: BFS with a queue and a visited array.
    // TC: O(n * (A + 1)), SC: O(A + 1).
    public static int bfs(int[] coins, int amount) {
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[amount + 1];

        queue.offer(0);
        visited[0] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            // Each BFS level corresponds to one additional coin.
            for (int i = 0; i < size; i++) {
                int current = queue.poll();
                if (current == amount) return level;

                for (int coin : coins) {
                    // Check before addition to avoid integer overflow.
                    if (coin <= amount - current) {
                        int next = current + coin;
                        if (!visited[next]) {
                            visited[next] = true;
                            queue.offer(next);
                        }
                    }
                }
            }
            level++;
        }
        return -1;
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected
                    + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {1, 2, 5}, {2}, {1}, {1, 2, 5},
                {1, 3, 4}, {2, 4}, {5, 2, 1},
                {7}, {2, 3}, {Integer.MAX_VALUE, 1}
        };
        int[] amounts = {11, 3, 0, 6, 6, 7, 11, 14, 1, 4};
        int[] expected = {3, -1, 0, 2, 2, -1, 3, 2, -1, 4};

        // Small cases are suitable for all seven approaches.
        for (int i = 0; i < inputs.length; i++) {
            int[] coins = inputs[i];
            int amount = amounts[i];
            System.out.println("\nTest " + (i + 1) + ": "
                    + Arrays.toString(coins) + ", amount = " + amount);
            check("Brute force", bruteForce(coins, amount), expected[i]);
            check("Pick / not pick", pickNotPick(coins, amount), expected[i]);
            check("1D memoization", memoization1D(coins, amount), expected[i]);
            check("2D memoization", memoization2D(coins, amount), expected[i]);
            check("2D tabulation", tabulation2D(coins, amount), expected[i]);
            check("Space-optimized DP", spaceOptimizedDP(coins, amount), expected[i]);
            check("BFS", bfs(coins, amount), expected[i]);
        }

        // Large amount: use iterative approaches to avoid recursive stack overflow.
        int[] coins = {1, 5, 10, 25};
        check("Large case - 2D tabulation", tabulation2D(coins, 10000), 400);
        check("Large case - optimized DP", spaceOptimizedDP(coins, 10000), 400);
        check("Large case - BFS", bfs(coins, 10000), 400);

        System.out.println("\nAll 73 checks passed.");
    }
}
