class Solution {
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length;
        List<int[]> ones1 = new ArrayList<>();
        List<int[]> ones2 = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (img1[r][c] == 1) {
                    ones1.add(new int[] {r, c});
                }
                if (img2[r][c] == 1) {
                    ones2.add(new int[] {r, c});
                }
            }
        }
        int[][] count = new int[2 * n][2 * n]; // count[dr + n][dc + n]: pairs matched by the shift (dr, dc)
        int best = 0;
        for (int[] a : ones1) {
            for (int[] b : ones2) {
                int dr = b[0] - a[0] + n;
                int dc = b[1] - a[1] + n;
                best = Math.max(best, ++count[dr][dc]);
            }
        }
        return best;
    }
}
