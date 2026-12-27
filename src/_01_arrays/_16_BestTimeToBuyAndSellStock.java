package _01_arrays;

import java.util.Arrays;

/**
 * LeetCode 121: Best Time to Buy and Sell Stock.
 * At most one transaction; buy before sell, or return 0.
 */
public class _16_BestTimeToBuyAndSellStock {

    // Approach 1: Brute force | O(N^2) time, O(1) space.
    public static int bruteForce(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                maxProfit = Math.max(maxProfit, prices[j] - prices[i]);
            }
        }
        return maxProfit;
    }

    // Approach 2: Prefix minimum array | O(N) time, O(N) space.
    public static int prefixMinimum(int[] prices) {
        int n = prices.length;
        int[] prefixMin = new int[n];
        prefixMin[0] = prices[0];
        for (int i = 1; i < n; i++) {
            prefixMin[i] = Math.min(prefixMin[i - 1], prices[i]);
        }
        int maxProfit = 0;
        for (int i = 1; i < n; i++) {
            // Buy strictly before the selling day.
            maxProfit = Math.max(maxProfit, prices[i] - prefixMin[i - 1]);
        }
        return maxProfit;
    }

    // Approach 3: Suffix maximum array | O(N) time, O(N) space.
    public static int suffixMaximum(int[] prices) {
        int n = prices.length;
        int[] suffixMax = new int[n];
        suffixMax[n - 1] = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixMax[i] = Math.max(prices[i], suffixMax[i + 1]);
        }
        int maxProfit = 0;
        for (int i = 0; i < n - 1; i++) {
            maxProfit = Math.max(maxProfit, suffixMax[i + 1] - prices[i]);
        }
        return maxProfit;
    }

    // Approach 4a: Buy/sell DP arrays | O(N) time, O(N) space.
    public static int dynamicProgramming(int[] prices) {
        int n = prices.length;
        int[] buy = new int[n];
        int[] sell = new int[n];
        buy[0] = -prices[0];
        sell[0] = 0;
        for (int i = 1; i < n; i++) {
            buy[i] = Math.max(buy[i - 1], -prices[i]);
            sell[i] = Math.max(sell[i - 1], buy[i - 1] + prices[i]);
        }
        return sell[n - 1];
    }

    // Approach 4b: Space-optimized DP | O(N) time, O(1) space.
    public static int optimizedDP(int[] prices) {
        int buy = -prices[0];
        int sell = 0;
        for (int i = 1; i < prices.length; i++) {
            // Use the previous buying state, before updating it.
            sell = Math.max(sell, buy + prices[i]);
            buy = Math.max(buy, -prices[i]);
        }
        return sell;
    }

    // Approach 5a: Kadane on difference array | O(N) time, O(N) space.
    public static int kadaneDifferenceArray(int[] prices) {
        int[] diff = new int[prices.length - 1];
        for (int i = 1; i < prices.length; i++) {
            diff[i - 1] = prices[i] - prices[i - 1];
        }
        int sum = 0;
        int maxProfit = 0;
        for (int d : diff) {
            sum = Math.max(0, sum + d);
            maxProfit = Math.max(maxProfit, sum);
        }
        return maxProfit;
    }

    // Approach 5b: Kadane with inline differences | O(N) time, O(1) space.
    public static int kadaneOptimized(int[] prices) {
        int sum = 0;
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            int diff = prices[i] - prices[i - 1];
            sum = Math.max(0, sum + diff);
            maxProfit = Math.max(maxProfit, sum);
        }
        return maxProfit;
    }

    // Approach 6a: Greedy minimum price | O(N) time, O(1) space.
    public static int greedy(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            maxProfit = Math.max(maxProfit, prices[i] - minPrice);
            minPrice = Math.min(minPrice, prices[i]);
        }
        return maxProfit;
    }

    // Approach 6b: Greedy if-else | O(N) time, O(1) space.
    public static int greedyIfElse(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                maxProfit = Math.max(maxProfit, prices[i] - minPrice);
            }
        }
        return maxProfit;
    }

    // Approach 6c: Greedy with transaction indices | O(N) time, O(1) space.
    // Zero-based indices; -1 for both days if no profitable transaction exists.
    public record Transaction(int profit, int buyIndex, int sellIndex) {}

    public static Transaction greedyWithDays(int[] prices) {
        int minPrice = prices[0];
        int minIndex = 0;
        int maxProfit = 0;
        int buyDay = -1;
        int sellDay = -1;
        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minPrice;
            if (profit > maxProfit) {
                maxProfit = profit;
                buyDay = minIndex;
                sellDay = i;
            }
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                minIndex = i;
            }
        }
        return new Transaction(maxProfit, buyDay, sellDay);
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        int[][] inputs = {
            {7, 1, 5, 3, 6, 4}, {7, 6, 4, 3, 1}, {5},
            {1, 2, 3, 4, 5}, {4, 4, 4}, {2, 1, 2, 0, 1},
            {3, 8, 1, 4}, {2, 4, 1}, {0, 10000}
        };
        int[] expected = {5, 0, 0, 4, 0, 1, 5, 2, 10000};

        for (int i = 0; i < inputs.length; i++) {
            int[] prices = inputs[i];
            int answer = expected[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(prices));
            check("Brute force", bruteForce(prices), answer);
            check("Prefix minimum", prefixMinimum(prices), answer);
            check("Suffix maximum", suffixMaximum(prices), answer);
            check("DP", dynamicProgramming(prices), answer);
            check("Optimized DP", optimizedDP(prices), answer);
            check("Kadane difference array", kadaneDifferenceArray(prices), answer);
            check("Optimized Kadane", kadaneOptimized(prices), answer);
            check("Greedy", greedy(prices), answer);
            check("Greedy if-else", greedyIfElse(prices), answer);
            Transaction transaction = greedyWithDays(prices);
            check("Greedy with days", transaction.profit(), answer);
            if (answer > 0) {
                int buy = transaction.buyIndex();
                int sell = transaction.sellIndex();
                if (buy < 0 || sell >= prices.length || buy >= sell
                        || prices[sell] - prices[buy] != answer) {
                    throw new AssertionError("Invalid transaction");
                }
                System.out.println("Buy day: " + (buy + 1) + ", Sell day: " + (sell + 1));
            } else if (transaction.buyIndex() != -1 || transaction.sellIndex() != -1) {
                throw new AssertionError("Expected no transaction");
            }
        }
        System.out.println("\nAll 90 result checks passed.");
    }
}
