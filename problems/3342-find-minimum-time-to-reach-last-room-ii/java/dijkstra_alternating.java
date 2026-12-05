class Solution {
    public int minTimeToReach(int[][] moveTime) {
        int m = moveTime.length;
        int n = moveTime[0].length;
        int[][] best = new int[m][n];
        for (int[] row : best) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        best[0][0] = 0;
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        heap.add(new int[] {0, 0, 0});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            if (cur[0] > best[cur[1]][cur[2]]) {
                continue;
            }
            int cost = (cur[1] + cur[2]) % 2 == 0 ? 1 : 2; // moves alternate 1, 2, 1, 2, ...
            for (int[] d : dirs) {
                int r = cur[1] + d[0];
                int c = cur[2] + d[1];
                if (r < 0 || c < 0 || r >= m || c >= n) {
                    continue;
                }
                int t = Math.max(cur[0], moveTime[r][c]) + cost;
                if (t < best[r][c]) {
                    best[r][c] = t;
                    heap.add(new int[] {t, r, c});
                }
            }
        }
        return best[m - 1][n - 1];
    }
}
