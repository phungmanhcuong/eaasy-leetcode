class Solution {
    public int checkRecord(int n) {
        final int mod = 1_000_000_007;
        // ways[a][l]: records so far with a absences (0 or 1) that end with exactly l late days (0, 1 or 2)
        long[][] ways = new long[2][3];
        ways[0][0] = 1; // the empty record
        for (int day = 0; day < n; day++) {
            long[][] next = new long[2][3];
            for (int a = 0; a < 2; a++) {
                for (int l = 0; l < 3; l++) {
                    long w = ways[a][l];
                    if (w == 0) {
                        continue;
                    }
                    next[a][0] = (next[a][0] + w) % mod; // 'P': the late run ends
                    if (a == 0) {
                        next[1][0] = (next[1][0] + w) % mod; // 'A': allowed once; the late run ends
                    }
                    if (l < 2) {
                        next[a][l + 1] = (next[a][l + 1] + w) % mod; // 'L': allowed while the run stays below 3
                    }
                }
            }
            ways = next;
        }
        long total = 0;
        for (long[] row : ways) {
            for (long w : row) {
                total += w;
            }
        }
        return (int) (total % mod);
    }
}
