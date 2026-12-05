class Solution {
    public char[][] rotateTheBox(char[][] box) {
        int m = box.length;
        int n = box[0].length;
        for (char[] row : box) {
            int free = n - 1; // where the next stone lands, moving from the right
            for (int c = n - 1; c >= 0; c--) {
                if (row[c] == '*') {
                    free = c - 1; // an obstacle: stones to its left stop before it
                } else if (row[c] == '#') {
                    row[c] = '.';
                    row[free--] = '#';
                }
            }
        }
        char[][] res = new char[n][m];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                res[c][m - 1 - r] = box[r][c]; // turn the box 90 degrees clockwise
            }
        }
        return res;
    }
}
