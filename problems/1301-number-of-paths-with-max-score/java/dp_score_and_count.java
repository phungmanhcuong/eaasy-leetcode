class Solution {
    public int[] pathsWithMaxScore(List<String> board) {
        final int mod = 1_000_000_007;
        int n = board.size();
        int[][] score = new int[n][n]; // best score from S to (r, c); -1 = unreachable
        int[][] ways = new int[n][n]; // number of paths with that best score
        for (int[] row : score) {
            Arrays.fill(row, -1);
        }
        score[n - 1][n - 1] = 0;
        ways[n - 1][n - 1] = 1;
        for (int r = n - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                char cell = board.get(r).charAt(c);
                if (cell == 'X' || (r == n - 1 && c == n - 1)) {
                    continue;
                }
                int[][] from = {{r + 1, c}, {r, c + 1}, {r + 1, c + 1}}; // we move up / left / up-left towards E
                for (int[] f : from) {
                    if (f[0] >= n || f[1] >= n || score[f[0]][f[1]] < 0) {
                        continue;
                    }
                    int s = score[f[0]][f[1]];
                    if (s > score[r][c]) {
                        score[r][c] = s;
                        ways[r][c] = ways[f[0]][f[1]];
                    } else if (s == score[r][c]) {
                        ways[r][c] = (ways[r][c] + ways[f[0]][f[1]]) % mod; // another way to the same best
                    }
                }
                if (score[r][c] >= 0 && cell != 'E') {
                    score[r][c] += cell - '0';
                }
            }
        }
        return score[0][0] < 0 ? new int[] {0, 0} : new int[] {score[0][0], ways[0][0]};
    }
}
