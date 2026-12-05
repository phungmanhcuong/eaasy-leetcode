class Solution {
    public int minPushBox(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int box = 0;
        int player = 0;
        int target = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 'B') {
                    box = r * n + c;
                } else if (grid[r][c] == 'S') {
                    player = r * n + c;
                } else if (grid[r][c] == 'T') {
                    target = r * n + c;
                }
            }
        }
        int cells = m * n;
        int[] pushes = new int[cells * cells]; // state = box * cells + player
        Arrays.fill(pushes, Integer.MAX_VALUE);
        Deque<int[]> deque = new ArrayDeque<>();
        pushes[box * cells + player] = 0;
        deque.add(new int[] {box, player, 0});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!deque.isEmpty()) {
            int[] s = deque.pollFirst();
            int b = s[0];
            int p = s[1];
            int d = s[2];
            if (d > pushes[b * cells + p]) {
                continue; // an outdated entry
            }
            if (b == target) {
                return d;
            }
            int pr = p / n;
            int pc = p % n;
            for (int[] dir : dirs) {
                int nr = pr + dir[0];
                int nc = pc + dir[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n || grid[nr][nc] == '#') {
                    continue;
                }
                int np = nr * n + nc;
                if (np == b) { // the player steps into the box: it is pushed one cell further
                    int br = nr + dir[0];
                    int bc = nc + dir[1];
                    if (br < 0 || br >= m || bc < 0 || bc >= n || grid[br][bc] == '#') {
                        continue;
                    }
                    int nb = br * n + bc;
                    if (d + 1 < pushes[nb * cells + np]) {
                        pushes[nb * cells + np] = d + 1;
                        deque.addLast(new int[] {nb, np, d + 1}); // a push costs 1
                    }
                } else if (d < pushes[b * cells + np]) {
                    pushes[b * cells + np] = d;
                    deque.addFirst(new int[] {b, np, d}); // walking is free
                }
            }
        }
        return -1;
    }
}
