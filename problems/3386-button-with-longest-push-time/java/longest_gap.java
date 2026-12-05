class Solution {
    public int buttonWithLongestTime(int[][] events) {
        int best = events[0][0];
        int longest = events[0][1]; // the first press starts at time 0
        for (int i = 1; i < events.length; i++) {
            int t = events[i][1] - events[i - 1][1];
            if (t > longest || (t == longest && events[i][0] < best)) {
                longest = t;
                best = events[i][0];
            }
        }
        return best;
    }
}
