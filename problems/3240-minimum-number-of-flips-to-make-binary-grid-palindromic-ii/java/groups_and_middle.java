class Solution {
    public int minFlips(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int flips = 0;
        for (int i = 0; i < m / 2; i++) {
            for (int j = 0; j < n / 2; j++) { // a group of 4 mirror cells
                int ones = grid[i][j] + grid[i][n - 1 - j] + grid[m - 1 - i][j] + grid[m - 1 - i][n - 1 - j];
                flips += Math.min(ones, 4 - ones); // all 0s or all 1s (4 ones keep the total a multiple of 4)
            }
        }
        int mismatched = 0; // mirror pairs on the middle row/column that differ
        int onePairs = 0; // mirror pairs on the middle row/column that are both 1
        if (m % 2 == 1) {
            for (int j = 0; j < n / 2; j++) {
                int a = grid[m / 2][j];
                int b = grid[m / 2][n - 1 - j];
                if (a != b) {
                    mismatched++;
                } else if (a == 1) {
                    onePairs++;
                }
            }
        }
        if (n % 2 == 1) {
            for (int i = 0; i < m / 2; i++) {
                int a = grid[i][n / 2];
                int b = grid[m - 1 - i][n / 2];
                if (a != b) {
                    mismatched++;
                } else if (a == 1) {
                    onePairs++;
                }
            }
        }
        if (m % 2 == 1 && n % 2 == 1) {
            flips += grid[m / 2][n / 2]; // the centre cell must be 0 (one 1 would break the multiple of 4)
        }
        // each mismatched pair costs 1 and can become 00 or 11; pairs of 1s add 2 ones each
        if (onePairs % 2 == 1 && mismatched == 0) {
            flips += 2; // break one pair of 1s
        } else {
            flips += mismatched; // a mismatched pair can absorb the odd pair of 1s
        }
        return flips;
    }
}
