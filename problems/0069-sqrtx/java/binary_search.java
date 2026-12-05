class Solution {
    public int mySqrt(int x) {
        int lo = 0;
        int hi = x; // the answer is the last r in [0, x] with r * r <= x
        while (lo < hi) {
            // upper middle, so that lo = mid always makes progress; in long, because hi + 1 can overflow int
            int mid = (int) (((long) lo + hi + 1) / 2);
            if ((long) mid * mid <= x) {
                lo = mid; // mid is a candidate: keep it
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }
}
