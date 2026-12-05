class Solution {
    public char[][] updateBoard(char[][] board, int[] click) {
        int m = board.length;
        int n = board[0].length;
        if (board[click[0]][click[1]] == 'M') {
            board[click[0]][click[1]] = 'X';
            return board;
        }
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(click);
        board[click[0]][click[1]] = 'B'; // mark when queued, so that no cell is queued twice
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];
            int mines = 0;
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = r + dr;
                    int nc = c + dc;
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && board[nr][nc] == 'M') {
                        mines++;
                    }
                }
            }
            if (mines > 0) {
                board[r][c] = (char) ('0' + mines);
                continue; // a number: do not spread from here
            }
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = r + dr;
                    int nc = c + dc;
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && board[nr][nc] == 'E') {
                        board[nr][nc] = 'B';
                        queue.add(new int[] {nr, nc});
                    }
                }
            }
        }
        return board;
    }
}
