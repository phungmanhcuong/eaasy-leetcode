class Solution {
    public double largestTriangleArea(int[][] points) {
        int n = points.length;
        int best = 0; // twice the largest area, as an integer
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    // cross product of the edges i->j and i->k: twice the signed area
                    int cross = (points[j][0] - points[i][0]) * (points[k][1] - points[i][1])
                            - (points[k][0] - points[i][0]) * (points[j][1] - points[i][1]);
                    best = Math.max(best, Math.abs(cross));
                }
            }
        }
        return best / 2.0;
    }
}
