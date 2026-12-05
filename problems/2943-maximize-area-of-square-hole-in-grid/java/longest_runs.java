class Solution {
    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        int side = Math.min(longestGap(hBars), longestGap(vBars)); // a square needs the same gap both ways
        return side * side;
    }

    /** Removing r bars in a row leaves a gap of r + 1. */
    private int longestGap(int[] bars) {
        int[] b = bars.clone();
        Arrays.sort(b);
        int best = 1;
        int run = 1;
        for (int i = 1; i < b.length; i++) {
            run = b[i] == b[i - 1] + 1 ? run + 1 : 1;
            best = Math.max(best, run);
        }
        return best + 1;
    }
}
