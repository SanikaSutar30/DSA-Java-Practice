package _21_numbertheory;

import java.util.Collections;
import java.util.List;

/**
 * HackerRank: Between Two Sets.
 * Count positive integers that are multiples of every element of a
 * and factors of every element of b. Both lists are nonempty and positive.
 */
public class _2_BetweenTwoSets {

    // N = a.size(), M = b.size(), R = size of the search range.
    // V = maximum input value, G = gcd(b), L = lcm(a).

    // Approach 1: Brute force
    // Time Complexity: O(N + M + R * (N + M))
    // Auxiliary Space Complexity: O(1)
    public static int bruteForce(List<Integer> a, List<Integer> b) {
        int start = Collections.max(a);
        int end = Collections.min(b);
        int count = 0;

        // Check each candidate between the two boundaries.
        for (long x = start; x <= end; x++) {
            boolean valid = true;

            // x must be a multiple of every element of a.
            for (int num : a) {
                if (x % num != 0) {
                    valid = false;
                    break;
                }
            }

            // x must divide every element of b.
            if (valid) {
                for (int num : b) {
                    if (num % x != 0) {
                        valid = false;
                        break;
                    }
                }
            }

            if (valid) {
                count++;
            }
        }

        return count;
    }

    // Approach 2: LCM + GCD (check multiples)
    // Time Complexity: O((N + M) log V + G/L), if a solution is possible.
    // Auxiliary Space Complexity: O(1)
    public static int lcmGcdApproach(List<Integer> a, List<Integer> b) {
        int gcd = commonGCD(b);
        int lcm = boundedLCM(a, gcd);

        // A zero result means the LCM cannot divide the GCD.
        if (lcm == 0) {
            return 0;
        }

        int count = 0;
        for (long multiple = lcm; multiple <= gcd; multiple += lcm) {
            if (gcd % multiple == 0) {
                count++;
            }
        }

        return count;
    }

    // Approach 3: LCM + GCD + divisor counting (Optimal)
    // Time Complexity: O((N + M) log V + sqrt(G/L)), if possible.
    // Auxiliary Space Complexity: O(1)
    public static int optimalApproach(List<Integer> a, List<Integer> b) {
        int gcd = commonGCD(b);
        int lcm = boundedLCM(a, gcd);

        if (lcm == 0) {
            return 0;
        }

        int ratio = gcd / lcm;
        int count = 0;

        // Divisors occur in pairs: i and ratio/i.
        // This condition avoids overflow from i*i.
        for (int i = 1; i <= ratio / i; i++) {
            if (ratio % i == 0) {
                count++;

                // Count the paired divisor only if it is different.
                if (i != ratio / i) {
                    count++;
                }
            }
        }

        return count;
    }

    // Euclidean algorithm | O(log V) time, O(1) auxiliary space.
    public static int getGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Use long for the multiplication to avoid int overflow.
    public static long getLCM(int a, int b) {
        return (long) (a / getGCD(a, b)) * b;
    }

    private static int commonGCD(List<Integer> b) {
        int gcd = b.get(0);
        for (int num : b) {
            gcd = getGCD(gcd, num);
        }
        return gcd;
    }

    // Each intermediate LCM must divide the final GCD;
    // otherwise no solution can exist. This also prevents LCM overflow.
    private static int boundedLCM(List<Integer> a, int gcd) {
        int lcm = 1;

        for (int num : a) {
            long next = getLCM(lcm, num);
            if (next > gcd || gcd % next != 0) {
                return 0;
            }
            lcm = (int) next;
        }

        return lcm;
    }

    private static void check(String approach, int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        List<List<Integer>> inputsA = List.of(
                List.of(2, 6), List.of(2, 4), List.of(3, 4),
                List.of(1), List.of(2), List.of(4), List.of(8, 12),
                List.of(Integer.MAX_VALUE - 1, Integer.MAX_VALUE));
        List<List<Integer>> inputsB = List.of(
                List.of(24, 36), List.of(16, 32, 96), List.of(24, 48),
                List.of(36), List.of(3), List.of(4), List.of(6, 12),
                List.of(Integer.MAX_VALUE));
        int[] expected = {2, 3, 2, 9, 0, 1, 0, 0};

        for (int i = 0; i < expected.length; i++) {
            List<Integer> a = inputsA.get(i);
            List<Integer> b = inputsB.get(i);
            System.out.println("\nTest " + (i + 1) + ": a = " + a + ", b = " + b);

            check("Brute force", bruteForce(a, b), expected[i]);
            check("LCM + GCD", lcmGcdApproach(a, b), expected[i]);
            check("Divisor counting", optimalApproach(a, b), expected[i]);
        }

        System.out.println("\nAll 24 checks passed.");
    }
}
