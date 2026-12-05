class Solution {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        int bestDiag = 0; // squared diagonal
        int bestArea = 0;
        for (int[] d : dimensions) {
            int diag = d[0] * d[0] + d[1] * d[1];
            int area = d[0] * d[1];
            if (diag > bestDiag || (diag == bestDiag && area > bestArea)) {
                bestDiag = diag;
                bestArea = area;
            }
        }
        return bestArea;
    }
}
