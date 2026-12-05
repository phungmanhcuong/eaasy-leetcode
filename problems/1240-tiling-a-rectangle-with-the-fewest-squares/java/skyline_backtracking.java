class Solution {
    private int n;
    private int m;
    private int best;

    public int tilingRectangle(int n, int m) {
        this.n = n;
        this.m = m;
        best = n * m; // unit squares always work
        search(new int[m], 0);
        return best;
    }

    /** heights[c]: how far column c is already filled (a skyline). */
    private void search(int[] heights, int count) {
        if (count >= best) {
            return; // cannot improve
        }
        int low = 0; // the leftmost column of minimum height
        for (int c = 1; c < m; c++) {
            if (heights[c] < heights[low]) {
                low = c;
            }
        }
        if (heights[low] == n) {
            best = count; // everything is filled
            return;
        }
        int width = 0; // how wide a square may be: the flat run of equal height starting at `low`
        while (low + width < m && heights[low + width] == heights[low]) {
            width++;
        }
        int largest = Math.min(width, n - heights[low]);
        for (int size = largest; size >= 1; size--) { // large squares first find good answers early
            for (int c = low; c < low + size; c++) {
                heights[c] += size;
            }
            search(heights, count + 1);
            for (int c = low; c < low + size; c++) {
                heights[c] -= size;
            }
        }
    }
}
