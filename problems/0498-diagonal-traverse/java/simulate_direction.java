class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] res = new int[m * n];
        int r = 0;
        int c = 0;
        boolean up = true; // moving towards the top-right
        for (int k = 0; k < res.length; k++) {
            res[k] = mat[r][c];
            if (up) {
                if (c == n - 1) { // right border: step down and turn (checked first: the top-right corner)
                    r++;
                    up = false;
                } else if (r == 0) { // top border: step right and turn
                    c++;
                    up = false;
                } else {
                    r--;
                    c++;
                }
            } else {
                if (r == m - 1) { // bottom border: step right and turn (checked first: the bottom-left corner)
                    c++;
                    up = true;
                } else if (c == 0) { // left border: step down and turn
                    r++;
                    up = true;
                } else {
                    r++;
                    c--;
                }
            }
        }
        return res;
    }
}
