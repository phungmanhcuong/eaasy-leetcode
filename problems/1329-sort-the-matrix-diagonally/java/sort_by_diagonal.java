class Solution {
    public int[][] diagonalSort(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        Map<Integer, PriorityQueue<Integer>> diagonals = new HashMap<>(); // row - column -> its values
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                diagonals.computeIfAbsent(r - c, k -> new PriorityQueue<>()).add(mat[r][c]);
            }
        }
        int[][] res = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                res[r][c] = diagonals.get(r - c).poll(); // going down a diagonal, take values smallest first
            }
        }
        return res;
    }
}
