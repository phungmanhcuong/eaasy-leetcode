class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length;
        int lo = 0;
        int hi = mat[0].length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            int row = 0;
            for (int r = 1; r < m; r++) {
                if (mat[r][mid] > mat[row][mid]) {
                    row = r; // the largest value in this column: bigger than its up and down neighbours
                }
            }
            int left = mid > 0 ? mat[row][mid - 1] : -1;
            int right = mid + 1 < mat[0].length ? mat[row][mid + 1] : -1;
            if (left > mat[row][mid]) {
                hi = mid - 1; // climbing left must end at a peak
            } else if (right > mat[row][mid]) {
                lo = mid + 1;
            } else {
                return new int[] {row, mid};
            }
        }
        return new int[] {-1, -1}; // never reached
    }
}
