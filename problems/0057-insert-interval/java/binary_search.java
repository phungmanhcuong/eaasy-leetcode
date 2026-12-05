class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        // lo: first interval whose END is >= the new start (first one not entirely before)
        int lo = 0;
        int hi = n;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (intervals[mid][1] < newInterval[0]) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        int first = lo;
        // hi: first interval whose START is > the new end (first one entirely after)
        hi = n;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (intervals[mid][0] <= newInterval[1]) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        int after = lo;
        int start = newInterval[0];
        int end = newInterval[1];
        if (first < after) { // intervals first..after-1 overlap: only the outer two decide the bounds
            start = Math.min(start, intervals[first][0]);
            end = Math.max(end, intervals[after - 1][1]);
        }
        int[][] res = new int[first + 1 + (n - after)][];
        System.arraycopy(intervals, 0, res, 0, first);
        res[first] = new int[] {start, end};
        System.arraycopy(intervals, after, res, first + 1, n - after);
        return res;
    }
}
