class Solution {
    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        int[][] cost = new int[m][n];
        for (int[] row : cost) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        Deque<int[]> deque = new ArrayDeque<>();
        cost[0][0] = grid.get(0).get(0); // the start cell counts too
        deque.add(new int[] {0, 0});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!deque.isEmpty()) {
            int[] c = deque.pollFirst();
            for (int[] d : dirs) {
                int r = c[0] + d[0];
                int q = c[1] + d[1];
                if (r < 0 || q < 0 || r >= m || q >= n) {
                    continue;
                }
                int w = grid.get(r).get(q); // 1 = unsafe cell
                if (cost[c[0]][c[1]] + w < cost[r][q]) {
                    cost[r][q] = cost[c[0]][c[1]] + w;
                    if (w == 0) {
                        deque.addFirst(new int[] {r, q}); // free step: look at it first
                    } else {
                        deque.addLast(new int[] {r, q});
                    }
                }
            }
        }
        return health - cost[m - 1][n - 1] >= 1;
    }
}
