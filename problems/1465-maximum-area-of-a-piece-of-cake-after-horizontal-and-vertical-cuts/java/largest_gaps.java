class Solution {
    public int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {
        long tallest = largestGap(h, horizontalCuts);
        long widest = largestGap(w, verticalCuts);
        return (int) (tallest * widest % 1_000_000_007);
    }

    /** The biggest distance between neighbouring cuts, counting the two edges of the cake as cuts. */
    private long largestGap(int size, int[] cuts) {
        int[] c = cuts.clone();
        Arrays.sort(c);
        long best = Math.max(c[0], size - c[c.length - 1]); // from an edge to the first / last cut
        for (int i = 1; i < c.length; i++) {
            best = Math.max(best, c[i] - c[i - 1]);
        }
        return best;
    }
}
