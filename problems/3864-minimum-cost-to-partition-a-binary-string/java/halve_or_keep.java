class Solution {
    private int[] ones;
    private long enc;
    private long flat;

    public long minCost(String s, int encCost, int flatCost) {
        int n = s.length();
        ones = new int[n + 1];
        for (int i = 0; i < n; i++) {
            ones[i + 1] = ones[i] + (s.charAt(i) - '0');
        }
        enc = encCost;
        flat = flatCost;
        return best(0, n);
    }

    private long best(int lo, int hi) { // the segment s[lo .. hi - 1]
        long len = hi - lo;
        long x = ones[hi] - ones[lo];
        long keep = x == 0 ? flat : len * x * enc;
        if (len % 2 == 1) {
            return keep; // odd: cannot be split
        }
        int mid = lo + (hi - lo) / 2;
        return Math.min(keep, best(lo, mid) + best(mid, hi));
    }
}
