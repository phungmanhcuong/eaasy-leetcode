class Solution {
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int[][] id = new int[n][n]; // 0 = water or not labelled yet; islands are numbered from 1
        List<Integer> size = new ArrayList<>();
        size.add(0); // size of "island 0": water
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int best = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1 && id[r][c] == 0) {
                    int label = size.size();
                    int count = 0;
                    Deque<int[]> stack = new ArrayDeque<>();
                    stack.push(new int[] {r, c});
                    id[r][c] = label;
                    while (!stack.isEmpty()) {
                        int[] cur = stack.pop();
                        count++;
                        for (int[] d : dirs) {
                            int nr = cur[0] + d[0];
                            int nc = cur[1] + d[1];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 1 && id[nr][nc] == 0) {
                                id[nr][nc] = label;
                                stack.push(new int[] {nr, nc});
                            }
                        }
                    }
                    size.add(count);
                    best = Math.max(best, count); // also covers a grid without water
                }
            }
        }
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    continue;
                }
                Set<Integer> around = new HashSet<>(); // distinct islands touching this water cell
                for (int[] d : dirs) {
                    int nr = r + d[0];
                    int nc = c + d[1];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                        around.add(id[nr][nc]);
                    }
                }
                int total = 1; // the flipped cell itself
                for (int label : around) {
                    total += size.get(label);
                }
                best = Math.max(best, total);
            }
        }
        return best;
    }
}
