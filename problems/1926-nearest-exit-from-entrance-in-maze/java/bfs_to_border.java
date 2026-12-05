class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length;
        int n = maze[0].length;
        boolean[][] seen = new boolean[m][n];
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {entrance[0], entrance[1], 0});
        seen[entrance[0]][entrance[1]] = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int[] d : dirs) {
                int y = cur[0] + d[0];
                int x = cur[1] + d[1];
                if (y < 0 || y >= m || x < 0 || x >= n || maze[y][x] == '+' || seen[y][x]) {
                    continue;
                }
                if (y == 0 || y == m - 1 || x == 0 || x == n - 1) {
                    return cur[2] + 1; // a border cell: an exit (never the entrance, which is already seen)
                }
                seen[y][x] = true;
                queue.add(new int[] {y, x, cur[2] + 1});
            }
        }
        return -1;
    }
}
