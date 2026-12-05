class Solution {
    public int minSessions(int[] tasks, int sessionTime) {
        int n = tasks.length;
        int[] sessions = new int[1 << n]; // for each set of finished tasks: fewest sessions ...
        int[] last = new int[1 << n]; // ... and, with that many, the least time used in the last session
        Arrays.fill(sessions, Integer.MAX_VALUE);
        sessions[0] = 1;
        last[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (sessions[mask] == Integer.MAX_VALUE) {
                continue;
            }
            for (int t = 0; t < n; t++) {
                if ((mask >> t & 1) == 1) {
                    continue;
                }
                int next = mask | (1 << t);
                int s = sessions[mask];
                int l = last[mask] + tasks[t];
                if (l > sessionTime) { // does not fit: start a new session with this task
                    s++;
                    l = tasks[t];
                }
                if (s < sessions[next] || (s == sessions[next] && l < last[next])) {
                    sessions[next] = s;
                    last[next] = l;
                }
            }
        }
        return sessions[(1 << n) - 1];
    }
}
