class Solution {
    public int[][] resultGrid(int[][] image, int threshold) {
        int m = image.length;
        int n = image[0].length;
        long[][] total = new long[m][n]; // sum of region values each cell belongs to
        int[][] count = new int[m][n]; // how many regions each cell belongs to
        for (int r = 0; r + 2 < m; r++) {
            for (int c = 0; c + 2 < n; c++) { // the 3x3 square with top-left (r, c)
                if (!isRegion(image, r, c, threshold)) {
                    continue;
                }
                int sum = 0;
                for (int i = r; i < r + 3; i++) {
                    for (int j = c; j < c + 3; j++) {
                        sum += image[i][j];
                    }
                }
                for (int i = r; i < r + 3; i++) {
                    for (int j = c; j < c + 3; j++) {
                        total[i][j] += sum / 9; // the region's value, rounded down
                        count[i][j]++;
                    }
                }
            }
        }
        int[][] res = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                res[i][j] = count[i][j] == 0 ? image[i][j] : (int) (total[i][j] / count[i][j]);
            }
        }
        return res;
    }

    private boolean isRegion(int[][] img, int r, int c, int threshold) {
        for (int i = r; i < r + 3; i++) {
            for (int j = c; j < c + 3; j++) {
                if (j + 1 < c + 3 && Math.abs(img[i][j] - img[i][j + 1]) > threshold) {
                    return false; // right neighbour too different
                }
                if (i + 1 < r + 3 && Math.abs(img[i][j] - img[i + 1][j]) > threshold) {
                    return false; // lower neighbour too different
                }
            }
        }
        return true;
    }
}
