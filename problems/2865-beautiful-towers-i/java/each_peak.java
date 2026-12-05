class Solution {
    public long maximumSumOfHeights(int[] heights) {
        int n = heights.length;
        long best = 0;
        for (int peak = 0; peak < n; peak++) {
            long sum = heights[peak];
            int h = heights[peak];
            for (int i = peak - 1; i >= 0; i--) {
                h = Math.min(h, heights[i]); // never taller than the tower closer to the peak
                sum += h;
            }
            h = heights[peak];
            for (int i = peak + 1; i < n; i++) {
                h = Math.min(h, heights[i]);
                sum += h;
            }
            best = Math.max(best, sum);
        }
        return best;
    }
}
