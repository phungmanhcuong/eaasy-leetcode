class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lo = 1;
        int hi = n; // the first bad version lies in [lo, hi]
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // not (lo + hi) / 2: that sum overflows for large n
            if (isBadVersion(mid)) {
                hi = mid; // mid is bad: the first bad one is mid or earlier
            } else {
                lo = mid + 1; // mid is good: the first bad one is later
            }
        }
        return lo;
    }
}
