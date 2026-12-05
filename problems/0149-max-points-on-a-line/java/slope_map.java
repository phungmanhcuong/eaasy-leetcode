class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        int best = Math.min(n, 2); // any two points lie on a line
        for (int i = 0; i < n; i++) {
            Map<Long, Integer> count = new HashMap<>(); // reduced direction from point i -> number of points
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) { // (dx, dy) and (-dx, -dy) are the same line
                    dx = -dx;
                    dy = -dy;
                }
                long key = ((long) dx << 32) ^ (dy & 0xffffffffL); // the pair packed into one number
                best = Math.max(best, count.merge(key, 1, Integer::sum) + 1); // + 1 for point i itself
            }
        }
        return best;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
