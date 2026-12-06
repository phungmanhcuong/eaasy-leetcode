import java.util.Arrays;

class Solution {
    public int maximalRectangle(char[][] matrix) {
        int n = matrix[0].length;
        int[] height = new int[n]; // ones straight up from this cell
        int[] left = new int[n]; // the rectangle of that height can start here ...
        int[] right = new int[n]; // ... and end just before here
        Arrays.fill(right, n);
        int best = 0;
        for (char[] row : matrix) {
            int curLeft = 0; // first column after the last 0 in this row
            for (int j = 0; j < n; j++) {
                if (row[j] == '1') {
                    height[j]++;
                    left[j] = Math.max(left[j], curLeft); // narrow to fit this row too
                } else {
                    height[j] = 0;
                    left[j] = 0; // no rectangle here: reset to the widest value
                    curLeft = j + 1;
                }
            }
            int curRight = n; // the last 0 seen from the right
            for (int j = n - 1; j >= 0; j--) {
                if (row[j] == '1') {
                    right[j] = Math.min(right[j], curRight);
                } else {
                    right[j] = n;
                    curRight = j;
                }
            }
            for (int j = 0; j < n; j++) {
                best = Math.max(best, height[j] * (right[j] - left[j]));
            }
        }
        return best;
    }
}
