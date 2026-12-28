package _01_arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Minimum Lights to Illuminate a Road (Medium).
 * A working bulb at i with radius lights[i] > 0 illuminates its clipped range.
 * Each additional bulb has radius 1 and may be placed at any position.
 * Return the minimum number of additional bulbs needed.
 */
public class _17_MinimumLightsToIlluminateARoad {

    // Approach 1: Direct marking + greedy | O(N^2) time, O(N) space.
    public static int directMarking(int[] lights) {
        int n = lights.length;
        boolean[] visible = new boolean[n];

        // Mark every position illuminated by existing bulbs.
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                for (int j = left; j <= right; j++) {
                    visible[j] = true;
                }
            }
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!visible[i]) {
                count++;

                // Place the new bulb as far right as possible while covering i.
                int position = Math.min(i + 1, n - 1);
                int left = Math.max(0, position - 1);
                int right = Math.min(n - 1, position + 1);
                for (int j = left; j <= right; j++) {
                    visible[j] = true;
                }
            }
        }
        return count;
    }

    // Approach 2: Interval sorting + greedy | O(N log N) time, O(N) space.
    public static int intervalSorting(int[] lights) {
        int n = lights.length;
        List<int[]> intervals = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                intervals.add(new int[]{left, right});
            }
        }

        // Sort each existing illumination interval by its left endpoint.
        intervals.sort((a, b) -> Integer.compare(a[0], b[0]));

        int count = 0;
        int coveredUntil = -1;
        int index = 0;
        int i = 0;

        while (i < n) {
            // Include all intervals that start on or before the current position.
            while (index < intervals.size() && intervals.get(index)[0] <= i) {
                coveredUntil = Math.max(coveredUntil, intervals.get(index)[1]);
                index++;
            }

            if (i <= coveredUntil) {
                // Existing coverage lets us skip an entire interval.
                i = coveredUntil + 1;
            } else {
                // Place a bulb at min(i + 1, n - 1), covering through i + 2
                // wherever those positions exist.
                count++;
                i += 3;
            }
        }
        return count;
    }

    // Approach 3: Difference array + prefix sum + greedy (optimal).
    // O(N) time, O(N) extra space.
    public static int differenceArray(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Each existing bulb contributes +1 over its illumination range.
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Convert difference array to existing illumination counts.
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        int count = 0;
        int i = 0;

        // Greedy: cover the leftmost invisible position and extend right.
        while (i < n) {
            if (diff[i] == 0) {
                count++;
                i += 3;
            } else {
                i++;
            }
        }

        return count;
    }

    // Submission-style entry point for the optimal solution.
    public static int minLights(int[] lights) {
        return differenceArray(lights);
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
            {0, 0, 0, 0},
            {0, 0, 0, 2, 0},
            {0, 0, 0},
            {1, 1, 1},
            {0},
            {1},
            {0, 0, 5, 0, 0},
            {0, 0, 1, 0, 1, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 0, 0, 0},
            {0, 1, 0, 0, 0},
            {9, 0, 0, 0, 0, 0, 0, 0, 0}
        };
        int[] expected = {2, 1, 1, 0, 1, 0, 0, 2, 3, 2, 1, 0};

        for (int i = 0; i < inputs.length; i++) {
            int[] lights = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + Arrays.toString(lights));

            check("Direct marking", directMarking(lights), expected[i]);
            check("Interval sorting", intervalSorting(lights), expected[i]);
            check("Difference array", differenceArray(lights), expected[i]);
            check("Optimal entry point", minLights(lights), expected[i]);
        }
        System.out.println("\nAll 48 result checks passed.");
    }
}
