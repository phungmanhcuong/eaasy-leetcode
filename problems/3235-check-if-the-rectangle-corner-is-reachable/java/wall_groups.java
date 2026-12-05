class Solution {
    private int[] parent;

    public boolean canReachCorner(int xCorner, int yCorner, int[][] circles) {
        int n = circles.length;
        parent = new int[n + 2]; // n = "top or left side", n + 1 = "bottom or right side"
        for (int i = 0; i < n + 2; i++) {
            parent[i] = i;
        }
        long X = xCorner;
        long Y = yCorner;
        for (int i = 0; i < n; i++) {
            long x = circles[i][0];
            long y = circles[i][1];
            long r = circles[i][2];
            if (covers(x, y, r, 0, 0) || covers(x, y, r, X, Y)) {
                return false; // a corner itself is blocked
            }
            boolean topLeft = (x <= r && y <= Y) || (Math.abs(y - Y) <= r && x <= X);
            boolean bottomRight = (Math.abs(x - X) <= r && y <= Y) || (y <= r && x <= X);
            if (topLeft) {
                union(i, n);
            }
            if (bottomRight) {
                union(i, n + 1);
            }
            for (int j = 0; j < i; j++) {
                long x2 = circles[j][0];
                long y2 = circles[j][1];
                long r2 = circles[j][2];
                long dx = x - x2;
                long dy = y - y2;
                boolean touch = dx * dx + dy * dy <= (r + r2) * (r + r2);
                // the touching point (between the centres, split by the radii) must lie inside the rectangle
                boolean inside = x * r2 + x2 * r < (r + r2) * X && y * r2 + y2 * r < (r + r2) * Y;
                if (touch && inside) {
                    union(i, j);
                }
            }
        }
        return find(n) != find(n + 1); // no wall from one side to the other
    }

    private boolean covers(long x, long y, long r, long px, long py) {
        return (x - px) * (x - px) + (y - py) * (y - py) <= r * r;
    }

    private int find(int a) {
        while (parent[a] != a) {
            parent[a] = parent[parent[a]];
            a = parent[a];
        }
        return a;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
