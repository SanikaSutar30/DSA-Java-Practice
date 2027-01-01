package _08_binarysearch;

/** LeetCode 278: First Bad Version. Local API simulation for runnable practice. */
public class _3_FirstBadVersion {
    private final int bad;
    private int calls;
    public _3_FirstBadVersion(int bad) { this.bad = bad; }

    // LeetCode supplies this API via VersionControl.
    private boolean isBadVersion(int version) {
        calls++;
        return version >= bad;
    }

    // Approach 1: Forward linear search. TC O(n), SC O(1).
    public int forwardSearch(int n) {
        for (int i = 1; i < n; i++)
            if (isBadVersion(i)) return i;
        return n;
    }

    // Approach 2: Backward linear search. TC O(n), SC O(1).
    public int backwardSearch(int n) {
        for (int i = n - 1; i >= 1; i--)
            if (!isBadVersion(i)) return i + 1;
        return 1;
    }

    // Approach 3: Recursive binary search. TC O(log n), SC O(log n).
    public int recursiveBinarySearch(int n) {
        return search(1, n);
    }
    private int search(int low, int high) {
        if (low == high) return low;
        int mid = low + (high - low) / 2;
        if (isBadVersion(mid)) return search(low, mid);
        return search(mid + 1, high);
    }

    // Approach 4: Iterative binary search with answer variable.
    // TC O(log n), SC O(1). Last version is guaranteed bad.
    public int binarySearchWithAnswer(int n) {
        int low = 1, high = n - 1, ans = n;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isBadVersion(mid)) {
                ans = mid;
                high = mid - 1;
            } else low = mid + 1;
        }
        return ans;
    }

    // Approach 5: Lower-bound binary search (optimal).
    // TC O(log n), SC O(1). Matches the user's final LeetCode implementation.
    public int firstBadVersion(int n) {
        int low = 1, high = n;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (isBadVersion(mid)) high = mid;
            else low = mid + 1;
        }
        return low;
    }

    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError("Expected " + expected + ", got " + actual);
    }

    public static void main(String[] args) {
        int[][] cases = {{5,4},{1,1},{5,1},{5,5},{10,4},{10,7},{100,99},
                {Integer.MAX_VALUE,1},{Integer.MAX_VALUE,Integer.MAX_VALUE},
                {Integer.MAX_VALUE,1073741824}};
        for (int[] test : cases) {
            int n = test[0], bad = test[1];
            _3_FirstBadVersion sol = new _3_FirstBadVersion(bad);
            // Avoid intentionally slow linear approaches for massive inputs.
            if (n <= 100) {
                check(sol.forwardSearch(n), bad);
                check(sol.backwardSearch(n), bad);
            }
            check(sol.recursiveBinarySearch(n), bad);
            check(sol.binarySearchWithAnswer(n), bad);
            sol.calls = 0;
            check(sol.firstBadVersion(n), bad);
            if (sol.calls > 31) throw new AssertionError("Too many API calls");
            System.out.println("n=" + n + ", bad=" + bad + ": PASS; optimal calls=" + sol.calls);
        }
    }
}
