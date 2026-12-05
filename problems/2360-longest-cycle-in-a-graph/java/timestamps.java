class Solution {
    public int longestCycle(int[] edges) {
        int n = edges.length;
        int[] stamp = new int[n]; // the global step at which each node was first reached (0 = not yet)
        int time = 1;
        int best = -1;
        for (int s = 0; s < n; s++) {
            if (stamp[s] != 0) {
                continue;
            }
            int walkStart = time; // stamps from this walk are >= walkStart
            int v = s;
            while (v != -1 && stamp[v] == 0) {
                stamp[v] = time++;
                v = edges[v];
            }
            if (v != -1 && stamp[v] >= walkStart) { // we met our own walk: a new cycle
                best = Math.max(best, time - stamp[v]);
            }
        }
        return best;
    }
}
