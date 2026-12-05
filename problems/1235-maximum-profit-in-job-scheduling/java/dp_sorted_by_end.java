class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(endTime[a], endTime[b]));
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            ends[i] = endTime[order[i]];
        }
        int[] best = new int[n + 1]; // best[i]: most profit using the first i jobs in end order
        for (int i = 1; i <= n; i++) {
            int job = order[i - 1];
            // number of jobs (in end order) that finish by the start of this one
            int lo = 0;
            int hi = i - 1;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (ends[mid] <= startTime[job]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            best[i] = Math.max(best[i - 1], best[lo] + profit[job]); // skip it, or take it
        }
        return best[n];
    }
}
