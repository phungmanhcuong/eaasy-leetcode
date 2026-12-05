class Solution {
    public long maximumValueSum(int[][] board) {
        int m = board.length;
        int n = board[0].length;
        List<int[]> rowBest = new ArrayList<>(); // {value, row, column}: the 3 best of each row
        for (int i = 0; i < m; i++) {
            Integer[] cols = new Integer[n];
            for (int j = 0; j < n; j++) {
                cols[j] = j;
            }
            final int r = i;
            Arrays.sort(cols, (a, b) -> Integer.compare(board[r][b], board[r][a]));
            for (int t = 0; t < Math.min(3, n); t++) {
                rowBest.add(new int[] {board[i][cols[t]], i, cols[t]});
            }
        }
        rowBest.sort((a, b) -> Integer.compare(b[0], a[0])); // best first
        List<int[]> cand = new ArrayList<>();
        int[] perCol = new int[n];
        for (int[] c : rowBest) {
            if (perCol[c[2]]++ < 3) { // keep only the 3 best of each column too
                cand.add(c);
            }
        }
        long best = Long.MIN_VALUE;
        int s = cand.size();
        for (int a = 0; a < Math.min(s, 13); a++) { // the biggest rook is among the first few
            int[] x = cand.get(a);
            int tried = 0;
            for (int b = a + 1; b < s && tried < 7; b++) { // the middle one: among the first 7 that fit
                int[] y = cand.get(b);
                if (y[1] == x[1] || y[2] == x[2]) {
                    continue;
                }
                tried++;
                for (int c = b + 1; c < s; c++) { // the third: the first one that fits is the best
                    int[] z = cand.get(c);
                    if (z[1] != x[1] && z[1] != y[1] && z[2] != x[2] && z[2] != y[2]) {
                        best = Math.max(best, (long) x[0] + y[0] + z[0]);
                        break;
                    }
                }
            }
        }
        return best;
    }
}
