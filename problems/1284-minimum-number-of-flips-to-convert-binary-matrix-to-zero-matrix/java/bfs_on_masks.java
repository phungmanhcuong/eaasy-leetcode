class Solution {
    public int minFlips(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int start = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 1) {
                    start |= 1 << (r * n + c);
                }
            }
        }
        int[] dist = new int[1 << (m * n)];
        Arrays.fill(dist, -1);
        dist[start] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            int state = queue.poll();
            if (state == 0) {
                return dist[state];
            }
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    int next = state;
                    int[][] around = {{0, 0}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}};
                    for (int[] d : around) {
                        int nr = r + d[0];
                        int nc = c + d[1];
                        if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                            next ^= 1 << (nr * n + nc);
                        }
                    }
                    if (dist[next] < 0) {
                        dist[next] = dist[state] + 1;
                        queue.add(next);
                    }
                }
            }
        }
        return -1;
    }
}
