class Solution {
    public String kthSmallestPath(int[] destination, int k) {
        int v = destination[0]; // moves down
        int h = destination[1]; // moves right
        int total = h + v;
        int[][] choose = new int[total + 1][total + 1]; // Pascal's triangle (the numbers stay small enough)
        for (int a = 0; a <= total; a++) {
            choose[a][0] = 1;
            for (int b = 1; b <= a; b++) {
                choose[a][b] = choose[a - 1][b - 1] + choose[a - 1][b];
            }
        }
        StringBuilder sb = new StringBuilder();
        while (h > 0 || v > 0) {
            if (h == 0) {
                sb.append('V');
                v--;
                continue;
            }
            int startWithH = choose[h - 1 + v][v]; // strings beginning with H ("H" < "V")
            if (k <= startWithH) {
                sb.append('H');
                h--;
            } else {
                sb.append('V'); // skip the whole H block
                k -= startWithH;
                v--;
            }
        }
        return sb.toString();
    }
}
