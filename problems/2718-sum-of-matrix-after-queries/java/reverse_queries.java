class Solution {
    public long matrixSumQueries(int n, int[][] queries) {
        boolean[] rowDone = new boolean[n];
        boolean[] colDone = new boolean[n];
        int rowsLeft = n; // rows not yet written by a later query
        int colsLeft = n;
        long sum = 0;
        for (int q = queries.length - 1; q >= 0; q--) { // the last write wins, so go backwards
            int type = queries[q][0];
            int idx = queries[q][1];
            int val = queries[q][2];
            if (type == 0 && !rowDone[idx]) {
                rowDone[idx] = true;
                rowsLeft--;
                sum += (long) val * colsLeft; // only the columns no later query has written
            } else if (type == 1 && !colDone[idx]) {
                colDone[idx] = true;
                colsLeft--;
                sum += (long) val * rowsLeft;
            }
        }
        return sum;
    }
}
