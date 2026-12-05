class Solution {
    private int m;
    private int n;
    private int top; // 3^(n-1): the weight of the oldest cell in the window
    private Integer[][][][] memo;

    public int getMaxGridHappiness(int m, int n, int introvertsCount, int extrovertsCount) {
        this.m = m;
        this.n = n;
        top = 1;
        for (int i = 1; i < n; i++) {
            top *= 3;
        }
        memo = new Integer[m * n][introvertsCount + 1][extrovertsCount + 1][top * 3];
        return best(0, introvertsCount, extrovertsCount, 0);
    }

    /** Best score for cells pos.. given who is in the last n cells (0 empty, 1 introvert, 2 extrovert). */
    private int best(int pos, int in, int ex, int window) {
        if (pos == m * n || (in == 0 && ex == 0)) {
            return 0;
        }
        if (memo[pos][in][ex][window] != null) {
            return memo[pos][in][ex][window];
        }
        int up = window / top; // the cell directly above (n cells back)
        int left = pos % n > 0 ? window % 3 : 0; // the cell to the left, if in the same row
        int shifted = (window % top) * 3; // drop the oldest cell, make room for the new one
        int result = best(pos + 1, in, ex, shifted); // leave this cell empty
        if (in > 0) {
            int gain = 120 + effect(1, up) + effect(1, left);
            result = Math.max(result, gain + best(pos + 1, in - 1, ex, shifted + 1));
        }
        if (ex > 0) {
            int gain = 40 + effect(2, up) + effect(2, left);
            result = Math.max(result, gain + best(pos + 1, in, ex - 1, shifted + 2));
        }
        memo[pos][in][ex][window] = result;
        return result;
    }

    /** Score change when a person of type `me` gets neighbour `other` (both sides of the pair). */
    private int effect(int me, int other) {
        if (other == 0) {
            return 0;
        }
        return (me == 1 ? -30 : 20) + (other == 1 ? -30 : 20);
    }
}
