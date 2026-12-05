class Solution {
    public int longestSubsequence(int[] nums) {
        final int maxV = 300;
        int[][] best = new int[maxV + 1][maxV + 1]; // best[v][d]: longest ending in v with last gap >= d
        boolean[] seen = new boolean[maxV + 1];
        int answer = 1;
        for (int x : nums) {
            int[] add = new int[maxV + 1]; // add[d]: a new subsequence ending in x with last gap exactly d
            for (int v = 1; v <= maxV; v++) {
                if (seen[v]) {
                    int d = Math.abs(x - v);
                    add[d] = Math.max(add[d], best[v][d] + 1); // the previous gap must be >= d
                }
            }
            int run = 1; // x alone counts for every gap
            for (int d = maxV; d >= 0; d--) {
                run = Math.max(run, add[d]); // suffix maximum: last gap >= d
                best[x][d] = Math.max(best[x][d], run);
                answer = Math.max(answer, best[x][d]);
            }
            seen[x] = true;
        }
        return answer;
    }
}
