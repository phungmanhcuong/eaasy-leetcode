class Solution {
    private int[] parent;

    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        int outside = m * n; // one extra node that stands for "connected to the border"
        parent = new int[m * n + 1];
        for (int i = 0; i <= m * n; i++) {
            parent[i] = i;
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] != 'O') {
                    continue;
                }
                int id = r * n + c;
                if (r == 0 || r == m - 1 || c == 0 || c == n - 1) {
                    union(id, outside);
                }
                if (r + 1 < m && board[r + 1][c] == 'O') {
                    union(id, id + n); // the cell below
                }
                if (c + 1 < n && board[r][c + 1] == 'O') {
                    union(id, id + 1); // the cell to the right
                }
            }
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O' && find(r * n + c) != find(outside)) {
                    board[r][c] = 'X';
                }
            }
        }
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path halving
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
