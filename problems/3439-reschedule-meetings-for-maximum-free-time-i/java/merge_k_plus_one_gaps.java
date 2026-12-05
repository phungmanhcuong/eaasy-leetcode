class Solution {
    public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
        int n = startTime.length;
        int[] gap = new int[n + 1]; // gap[i]: free time before meeting i (gap[n]: after the last)
        gap[0] = startTime[0];
        for (int i = 1; i < n; i++) {
            gap[i] = startTime[i] - endTime[i - 1];
        }
        gap[n] = eventTime - endTime[n - 1];
        int window = 0;
        int best = 0;
        for (int i = 0; i <= n; i++) {
            window += gap[i];
            if (i >= k + 1) {
                window -= gap[i - k - 1]; // keep exactly k + 1 gaps
            }
            best = Math.max(best, window);
        }
        return best;
    }
}
