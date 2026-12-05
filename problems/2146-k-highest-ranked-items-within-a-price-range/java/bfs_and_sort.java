class Solution {
    public List<List<Integer>> highestRankedKItems(int[][] grid, int[] pricing, int[] start, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dist = new int[m][n];
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        dist[start[0]][start[1]] = 0;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(start);
        List<int[]> items = new ArrayList<>(); // {distance, price, row, col}
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];
            int price = grid[r][c];
            if (price >= pricing[0] && price <= pricing[1]) {
                items.add(new int[] {dist[r][c], price, r, c});
            }
            for (int[] s : steps) {
                int nr = r + s[0];
                int nc = c + s[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] != 0 && dist[nr][nc] == -1) {
                    dist[nr][nc] = dist[r][c] + 1; // 0 is a wall
                    queue.add(new int[] {nr, nc});
                }
            }
        }
        items.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] != b[1] ? a[1] - b[1]
            : a[2] != b[2] ? a[2] - b[2] : a[3] - b[3]); // closer, cheaper, higher row, left column first
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < Math.min(k, items.size()); i++) {
            res.add(List.of(items.get(i)[2], items.get(i)[3]));
        }
        return res;
    }
}
