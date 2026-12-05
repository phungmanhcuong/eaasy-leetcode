class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        int best = Math.min(n, 2);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int count = 2;
                long dx = points[j][0] - points[i][0];
                long dy = points[j][1] - points[i][1];
                for (int k = j + 1; k < n; k++) {
                    // k lies on the line through i and j when the cross product of the two directions is 0
                    if (dx * (points[k][1] - points[i][1]) == dy * (points[k][0] - points[i][0])) {
                        count++;
                    }
                }
                best = Math.max(best, count);
            }
        }
        return best;
    }
}
