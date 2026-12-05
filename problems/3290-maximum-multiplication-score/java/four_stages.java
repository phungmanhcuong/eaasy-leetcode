class Solution {
    public long maxScore(int[] a, int[] b) {
        long none = Long.MIN_VALUE / 4;
        long[] best = {0, none, none, none, none}; // best[j]: a[0..j-1] already used
        for (int x : b) {
            for (int j = 4; j >= 1; j--) { // high stages first, so x is used at most once
                if (best[j - 1] != none) {
                    best[j] = Math.max(best[j], best[j - 1] + (long) a[j - 1] * x);
                }
            }
        }
        return best[4];
    }
}
