class Solution {
    public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
        int rows = grid.length;
        int cols = grid[0].length();
        int cells = rows * cols;
        int mouse = 0;
        int cat = 0;
        int food = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char ch = grid[r].charAt(c);
                if (ch == 'M') {
                    mouse = r * cols + c;
                } else if (ch == 'C') {
                    cat = r * cols + c;
                } else if (ch == 'F') {
                    food = r * cols + c;
                }
            }
        }
        List<List<Integer>> mouseMoves = moves(grid, mouseJump);
        List<List<Integer>> catMoves = moves(grid, catJump);
        final int mouseWins = 1;
        final int catWins = 2;
        int[][][] result = new int[cells][cells][2]; // [mouse][cat][0: mouse to move, 1: cat to move]
        int[][][] movesLeft = new int[cells][cells][2]; // moves not yet known to lose
        Deque<int[]> queue = new ArrayDeque<>();
        for (int m = 0; m < cells; m++) {
            for (int c = 0; c < cells; c++) {
                if (mouseMoves.get(m) == null || catMoves.get(c) == null) {
                    continue; // a wall
                }
                movesLeft[m][c][0] = mouseMoves.get(m).size();
                movesLeft[m][c][1] = catMoves.get(c).size();
                for (int t = 0; t < 2; t++) {
                    int end = m == c || c == food ? catWins : m == food ? mouseWins : 0; // finished games
                    if (end != 0) {
                        result[m][c][t] = end;
                        queue.add(new int[] {m, c, t});
                    }
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] s = queue.poll();
            int m = s[0];
            int c = s[1];
            int t = s[2];
            int r = result[m][c][t];
            if (t == 0) { // the cat moved last: earlier positions are (m, c', cat to move)
                for (int pc : catMoves.get(c)) {
                    if (result[m][pc][1] != 0) {
                        continue;
                    }
                    if (r == catWins || --movesLeft[m][pc][1] == 0) {
                        result[m][pc][1] = r == catWins ? catWins : mouseWins; // a winning move, or no escape
                        queue.add(new int[] {m, pc, 1});
                    }
                }
            } else { // the mouse moved last: earlier positions are (m', c, mouse to move)
                for (int pm : mouseMoves.get(m)) {
                    if (result[pm][c][0] != 0) {
                        continue;
                    }
                    if (r == mouseWins || --movesLeft[pm][c][0] == 0) {
                        result[pm][c][0] = r == mouseWins ? mouseWins : catWins;
                        queue.add(new int[] {pm, c, 0});
                    }
                }
            }
        }
        return result[mouse][cat][0] == mouseWins; // undecided means endless play: the cat wins
    }

    /** For every open cell, the cells reachable in one jump (including staying put); null for walls. */
    private List<List<Integer>> moves(String[] grid, int jump) {
        int rows = grid.length;
        int cols = grid[0].length();
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r].charAt(c) == '#') {
                    res.add(null);
                    continue;
                }
                List<Integer> list = new ArrayList<>();
                list.add(r * cols + c); // staying is allowed
                for (int[] d : dirs) {
                    for (int step = 1; step <= jump; step++) {
                        int y = r + d[0] * step;
                        int x = c + d[1] * step;
                        if (y < 0 || y >= rows || x < 0 || x >= cols || grid[y].charAt(x) == '#') {
                            break; // cannot jump over a wall
                        }
                        list.add(y * cols + x);
                    }
                }
                res.add(list);
            }
        }
        return res;
    }
}
