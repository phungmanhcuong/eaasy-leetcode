class Solution {
    public boolean isToeplitzMatrix(int[][] matrix) {
        Map<Integer, Integer> valueOf = new HashMap<>(); // row - column identifies a diagonal
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[0].length; c++) {
                Integer known = valueOf.putIfAbsent(r - c, matrix[r][c]);
                if (known != null && known != matrix[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }
}
