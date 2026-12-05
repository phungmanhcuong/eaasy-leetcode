class Solution {
    public int[] sumAndMultiply(String s, int[][] queries) {
        final long mod = 1_000_000_007L;
        int n = s.length();
        long[] val = new long[n + 1]; // number made of the non-zero digits of the prefix
        int[] cnt = new int[n + 1]; // how many non-zero digits
        long[] sum = new long[n + 1]; // their digit sum
        long[] pow10 = new long[n + 1];
        pow10[0] = 1;
        for (int i = 0; i < n; i++) {
            int d = s.charAt(i) - '0';
            pow10[i + 1] = pow10[i] * 10 % mod;
            val[i + 1] = d == 0 ? val[i] : (val[i] * 10 + d) % mod;
            cnt[i + 1] = cnt[i] + (d == 0 ? 0 : 1);
            sum[i + 1] = sum[i] + d;
        }
        int[] res = new int[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int l = queries[t][0];
            int r = queries[t][1] + 1;
            long x = ((val[r] - val[l] * pow10[cnt[r] - cnt[l]]) % mod + mod) % mod; // like a rolling hash
            res[t] = (int) (x * ((sum[r] - sum[l]) % mod) % mod);
        }
        return res;
    }
}
