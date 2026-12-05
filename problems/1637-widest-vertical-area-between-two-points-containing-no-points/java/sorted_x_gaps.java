class Solution {
    public int maxWidthOfVerticalArea(int[][] points) {
        int[] xs = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            xs[i] = points[i][0]; // the height of a vertical strip does not matter
        }
        Arrays.sort(xs);
        int best = 0;
        for (int i = 1; i < xs.length; i++) {
            best = Math.max(best, xs[i] - xs[i - 1]);
        }
        return best;
    }
}
