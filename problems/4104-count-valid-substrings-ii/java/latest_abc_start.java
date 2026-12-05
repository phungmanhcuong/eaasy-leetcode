class Solution {
    public long countValidSubstrings(String s) {
        int n = s.length();
        int[][] last = new int[3][n]; // last[ch][i] = last index <= i holding letter ch, or -1
        for (int ch = 0; ch < 3; ch++) {
            int seen = -1;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) - 'a' == ch) {
                    seen = i;
                }
                last[ch][i] = seen;
            }
        }
        long total = 0;
        for (int r = 0; r < n; r++) {
            int latest = -1; // latest start that still contains a, b, c in order
            int c = last[2][r];
            if (c > 0) {
                int b = last[1][c - 1];
                if (b > 0) {
                    latest = last[0][b - 1];
                }
            }
            total += r - latest; // starts after it are valid
        }
        return total;
    }
}
