class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;
        boolean[][] seen = new boolean[m][n];
        // entries {level, row, col}: cells on the current boundary with the water level that holds there
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (r == 0 || r == m - 1 || c == 0 || c == n - 1) {
                    heap.add(new int[] {heightMap[r][c], r, c}); // the outer border holds no water
                    seen[r][c] = true;
                }
            }
        }
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        int water = 0;
        while (!heap.isEmpty()) {
            int[] cell = heap.poll(); // the lowest point of the boundary: water inside cannot stand higher than this
            for (int d = 0; d < 4; d++) {
                int r = cell[1] + dr[d];
                int c = cell[2] + dc[d];
                if (r < 0 || r >= m || c < 0 || c >= n || seen[r][c]) {
                    continue;
                }
                seen[r][c] = true;
                water += Math.max(0, cell[0] - heightMap[r][c]); // fill the neighbour up to the boundary level
                heap.add(new int[] {Math.max(cell[0], heightMap[r][c]), r, c}); // it joins the boundary
            }
        }
        return water;
    }
}
