class Solution {
    public int minRectanglesToCoverPoints(int[][] points, int w) {
        int[] xs = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            xs[i] = points[i][0]; // only x matters: rectangles can be as tall as needed
        }
        Arrays.sort(xs);
        int count = 0;
        long coveredTo = Long.MIN_VALUE;
        for (int x : xs) {
            if (x > coveredTo) {
                count++; // start a new rectangle at this point
                coveredTo = (long) x + w;
            }
        }
        return count;
    }
}
