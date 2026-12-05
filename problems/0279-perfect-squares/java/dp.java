class Solution {
    public int numSquares(int n) {
        int[] best = new int[n + 1]; // best[x]: fewest squares that add up to x
        for (int x = 1; x <= n; x++) {
            best[x] = x; // 1 + 1 + ... + 1 always works
            for (int k = 1; k * k <= x; k++) {
                best[x] = Math.min(best[x], best[x - k * k] + 1); // the last square used is k * k
            }
        }
        return best[n];
    }
}
