class Solution {
    public int videoStitching(int[][] clips, int time) {
        final int inf = 1_000_000;
        int[] need = new int[time + 1]; // need[t]: fewest clips that cover [0, t]
        Arrays.fill(need, inf);
        need[0] = 0;
        for (int t = 1; t <= time; t++) {
            for (int[] clip : clips) {
                if (clip[0] < t && t <= clip[1]) { // this clip can be the last one covering up to t
                    need[t] = Math.min(need[t], need[clip[0]] + 1);
                }
            }
        }
        return need[time] >= inf ? -1 : need[time];
    }
}
