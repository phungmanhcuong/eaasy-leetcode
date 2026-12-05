class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        Deque<int[]> stack = new ArrayDeque<>();
        // 1. every 'O' on the border is safe: mark it and start a search from it
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                boolean border = r == 0 || r == m - 1 || c == 0 || c == n - 1;
                if (border && board[r][c] == 'O') {
                    board[r][c] = 'S';
                    stack.push(new int[] {r, c});
                }
            }
        }
        // 2. everything connected to a safe cell is safe
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!stack.isEmpty()) {
            int[] cell = stack.pop();
            for (int[] d : dirs) {
                int r = cell[0] + d[0];
                int c = cell[1] + d[1];
                if (r >= 0 && r < m && c >= 0 && c < n && board[r][c] == 'O') {
                    board[r][c] = 'S';
                    stack.push(new int[] {r, c});
                }
            }
        }
        // 3. what is still 'O' is surrounded; safe cells get their 'O' back
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                board[r][c] = board[r][c] == 'S' ? 'O' : 'X';
            }
        }
    }
}
