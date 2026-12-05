class Solution {
    public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
        int n = startTime.length;
        int[] gap = new int[n + 1]; // gap[i]: free time before meeting i (gap[n]: after the last)
        gap[0] = startTime[0];
        for (int i = 1; i < n; i++) {
            gap[i] = startTime[i] - endTime[i - 1];
        }
        gap[n] = eventTime - endTime[n - 1];
        int[] prefMax = new int[n + 2]; // prefMax[i]: largest of gap[0 .. i-1]
        for (int i = 0; i <= n; i++) {
            prefMax[i + 1] = Math.max(prefMax[i], gap[i]);
        }
        int[] sufMax = new int[n + 2]; // sufMax[i]: largest of gap[i ..]
        for (int i = n; i >= 0; i--) {
            sufMax[i] = Math.max(sufMax[i + 1], gap[i]);
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            int len = endTime[i] - startTime[i];
            int joined = gap[i] + gap[i + 1]; // meeting i's own gaps always join
            int elsewhere = Math.max(prefMax[i], sufMax[i + 2]); // the largest gap not touching meeting i
            best = Math.max(best, elsewhere >= len ? joined + len : joined);
        }
        return best;
    }
}
