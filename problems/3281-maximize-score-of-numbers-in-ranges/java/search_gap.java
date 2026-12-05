class Solution {
    public int maxPossibleScore(int[] start, int d) {
        int[] s = start.clone();
        Arrays.sort(s);
        long lo = 0;
        long hi = (long) s[s.length - 1] + d - s[0]; // no gap can be bigger than the whole span
        while (lo < hi) {
            long mid = (lo + hi + 1) / 2;
            if (fits(s, d, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return (int) lo;
    }

    /** Can every chosen number be at least gap after the previous one? */
    private boolean fits(int[] s, int d, long gap) {
        long last = Long.MIN_VALUE / 2;
        for (int x : s) {
            long pick = Math.max(x, last + gap); // as early as allowed
            if (pick > (long) x + d) {
                return false; // does not fit in [x, x + d]
            }
            last = pick;
        }
        return true;
    }
}
