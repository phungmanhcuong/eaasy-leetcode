class Solution {
    public long maxScore(int[] points, int m) {
        long lo = 0;
        long hi = (long) (m + 1) / 2 * points[0]; // index 0 can get at most (m + 1) / 2 visits
        while (lo < hi) {
            long mid = lo + (hi - lo + 1) / 2;
            if (enough(points, m, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Can every index reach a score of at least x within m moves? */
    private boolean enough(int[] points, long m, long x) {
        int n = points.length;
        long moves = 0;
        long extra = 0; // visits this index already got from bouncing at the previous one
        for (int i = 0; i < n; i++) {
            long need = (x + points[i] - 1) / points[i] - extra; // visits still missing
            if (i == n - 1 && need <= 0) {
                break; // no need to step onto the last index
            }
            moves++; // step onto index i
            need--;
            if (need > 0) {
                moves += 2 * need; // bounce: i -> i + 1 -> i, once per missing visit
                extra = need;
            } else {
                extra = 0;
            }
            if (moves > m) {
                return false;
            }
        }
        return true;
    }
}
