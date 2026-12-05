class Solution {
    public long countIntersectingIntervals(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
        }
        Arrays.sort(starts);
        long apart = 0; // pairs where one interval ends before the other starts
        for (int[] iv : intervals) {
            int lo = 0;
            int hi = n;
            while (lo < hi) { // first start > end
                int mid = (lo + hi) / 2;
                if (starts[mid] <= iv[1]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            apart += n - lo; // these start after this interval ends
        }
        return (long) n * (n - 1) / 2 - apart;
    }
}
