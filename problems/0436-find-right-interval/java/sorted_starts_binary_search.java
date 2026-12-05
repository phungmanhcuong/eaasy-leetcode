class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        Integer[] byStart = new Integer[n]; // interval indices, ordered by start
        for (int i = 0; i < n; i++) {
            byStart[i] = i;
        }
        Arrays.sort(byStart, (a, b) -> Integer.compare(intervals[a][0], intervals[b][0]));
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            int end = intervals[i][1];
            int lo = 0;
            int hi = n; // first position in byStart whose start is >= end
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (intervals[byStart[mid]][0] < end) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            res[i] = lo == n ? -1 : byStart[lo];
        }
        return res;
    }
}
