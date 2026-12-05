class Solution {
    public long nthSmallest(long n, int k) {
        long[][] c = new long[51][51]; // c[a][b] = a choose b
        for (int a = 0; a <= 50; a++) {
            c[a][0] = 1;
            for (int b = 1; b <= a; b++) {
                c[a][b] = c[a - 1][b - 1] + c[a - 1][b];
            }
        }
        long ans = 0;
        for (int bit = 49; bit >= 0 && k > 0; bit--) {
            long zeroHere = c[bit][k]; // numbers that keep this bit at 0 and place all k ones below it
            if (n > zeroHere) {
                ans |= 1L << bit; // the answer is further on: this bit must be 1
                n -= zeroHere;
                k--;
            }
        }
        return ans;
    }
}
