class Solution {
    private int p;
    private int[][] dist; // dist[a][b]: knight moves between point a and point b (point p = the start)
    private Integer[][] memo;

    public int maxMoves(int kx, int ky, int[][] positions) {
        p = positions.length;
        int[][] pts = new int[p + 1][];
        for (int i = 0; i < p; i++) {
            pts[i] = positions[i];
        }
        pts[p] = new int[] {kx, ky};
        dist = new int[p + 1][p + 1];
        for (int a = 0; a <= p; a++) {
            int[][] d = bfs(pts[a][0], pts[a][1]);
            for (int b = 0; b <= p; b++) {
                dist[a][b] = d[pts[b][0]][pts[b][1]];
            }
        }
        memo = new Integer[1 << p][p + 1];
        return play((1 << p) - 1, p);
    }

    /** Total moves from here when the pawns in `left` remain and the knight stands on point `at`. */
    private int play(int left, int at) {
        if (left == 0) {
            return 0;
        }
        if (memo[left][at] != null) {
            return memo[left][at];
        }
        boolean alice = (p - Integer.bitCount(left)) % 2 == 0; // Alice moves when an even number of pawns is gone
        int best = alice ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (int i = 0; i < p; i++) {
            if ((left >> i & 1) == 1) {
                int v = dist[at][i] + play(left & ~(1 << i), i);
                best = alice ? Math.max(best, v) : Math.min(best, v);
            }
        }
        return memo[left][at] = best;
    }

    private int[][] bfs(int sx, int sy) {
        int[][] d = new int[50][50];
        for (int[] row : d) {
            Arrays.fill(row, -1);
        }
        int[][] moves = {{1, 2}, {2, 1}, {-1, 2}, {-2, 1}, {1, -2}, {2, -1}, {-1, -2}, {-2, -1}};
        Deque<int[]> queue = new ArrayDeque<>();
        d[sx][sy] = 0;
        queue.add(new int[] {sx, sy});
        while (!queue.isEmpty()) {
            int[] c = queue.poll();
            for (int[] m : moves) {
                int x = c[0] + m[0];
                int y = c[1] + m[1];
                if (x >= 0 && y >= 0 && x < 50 && y < 50 && d[x][y] == -1) {
                    d[x][y] = d[c[0]][c[1]] + 1;
                    queue.add(new int[] {x, y});
                }
            }
        }
        return d;
    }
}
