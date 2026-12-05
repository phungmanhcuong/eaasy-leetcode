class Solution {
    public int maxIncreasingCells(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        Integer[] cells = new Integer[m * n];
        for (int i = 0; i < m * n; i++) {
            cells[i] = i;
        }
        Arrays.sort(cells, (a, b) -> Integer.compare(mat[a / n][a % n], mat[b / n][b % n])); // small values first
        int[] rowBest = new int[m]; // the longest path ending in each row so far
        int[] colBest = new int[n];
        int best = 0;
        for (int i = 0; i < m * n; ) {
            int j = i;
            int value = mat[cells[i] / n][cells[i] % n];
            while (j < m * n && mat[cells[j] / n][cells[j] % n] == value) {
                j++; // the group of cells with this value
            }
            int[] here = new int[j - i];
            for (int k = i; k < j; k++) { // equal values cannot follow each other: read the old bests
                int r = cells[k] / n;
                int c = cells[k] % n;
                here[k - i] = 1 + Math.max(rowBest[r], colBest[c]);
            }
            for (int k = i; k < j; k++) { // then update the bests for the next values
                int r = cells[k] / n;
                int c = cells[k] % n;
                rowBest[r] = Math.max(rowBest[r], here[k - i]);
                colBest[c] = Math.max(colBest[c], here[k - i]);
                best = Math.max(best, here[k - i]);
            }
            i = j;
        }
        return best;
    }
}
