class Solution {
    public int zigZagArrays(int n, int l, int r) {
        final long mod = 1_000_000_007L;
        int m = r - l + 1;
        long[] up = new long[m]; // arrays of the current length ending at value i after a step up
        long[] down = new long[m];
        for (int i = 0; i < m; i++) {
            up[i] = i; // length 2: any smaller first value
            down[i] = m - 1 - i; // any bigger first value
        }
        for (int len = 3; len <= n; len++) {
            long[] nu = new long[m];
            long[] nd = new long[m];
            long run = 0;
            for (int i = 0; i < m; i++) {
                nu[i] = run; // going up now: the last step went down, from a smaller value
                run = (run + down[i]) % mod;
            }
            run = 0;
            for (int i = m - 1; i >= 0; i--) {
                nd[i] = run; // going down now: the last step went up, from a bigger value
                run = (run + up[i]) % mod;
            }
            up = nu;
            down = nd;
        }
        long total = 0;
        for (int i = 0; i < m; i++) {
            total = (total + up[i] + down[i]) % mod;
        }
        return (int) total;
    }
}
