class Solution {
    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int n = grid.size();
        int[][] dist = new int[n][n]; // steps to the nearest thief
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        Deque<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid.get(r).get(c) == 1) {
                    dist[r][c] = 0;
                    queue.add(new int[] {r, c}); // all thieves start together
                }
            }
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int[] d : dirs) {
                int r = cur[0] + d[0];
                int c = cur[1] + d[1];
                if (r >= 0 && c >= 0 && r < n && c < n && dist[r][c] == -1) {
                    dist[r][c] = dist[cur[0]][cur[1]] + 1;
                    queue.add(new int[] {r, c});
                }
            }
        }
        // grow the path from the safest reachable cell first; the answer is the smallest value on the way
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        boolean[][] seen = new boolean[n][n];
        heap.add(new int[] {dist[0][0], 0, 0});
        seen[0][0] = true;
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            if (cur[1] == n - 1 && cur[2] == n - 1) {
                return cur[0];
            }
            for (int[] d : dirs) {
                int r = cur[1] + d[0];
                int c = cur[2] + d[1];
                if (r >= 0 && c >= 0 && r < n && c < n && !seen[r][c]) {
                    seen[r][c] = true;
                    heap.add(new int[] {Math.min(cur[0], dist[r][c]), r, c});
                }
            }
        }
        return 0;
    }
}
