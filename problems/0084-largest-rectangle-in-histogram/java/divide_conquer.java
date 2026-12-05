class Solution {
    public int largestRectangleArea(int[] heights) {
        return solve(heights, 0, heights.length - 1);
    }

    /** Largest rectangle inside heights[lo..hi]. */
    private int solve(int[] heights, int lo, int hi) {
        if (lo > hi) {
            return 0;
        }
        int min = lo;
        for (int i = lo + 1; i <= hi; i++) {
            if (heights[i] < heights[min]) {
                min = i;
            }
        }
        // either the rectangle spans the whole range at the lowest height, or it avoids the lowest bar
        int across = heights[min] * (hi - lo + 1);
        return Math.max(across, Math.max(solve(heights, lo, min - 1), solve(heights, min + 1, hi)));
    }
}
