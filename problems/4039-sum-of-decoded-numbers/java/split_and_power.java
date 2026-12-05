class Solution {
    private static final long MOD = 1_000_000_007L;

    public int sumDecoded(long[] nums) {
        long total = 0;
        for (long v : nums) {
            int width = (int) (v % 10);
            String d = Long.toString(v / 10);
            long x = Long.parseLong(d.substring(0, width)); // the first `width` digits
            long y = Long.parseLong(d.substring(width)); // the rest
            total = (total + pow(x, y)) % MOD;
        }
        return (int) total;
    }

    private long pow(long b, long e) {
        long r = 1;
        b %= MOD;
        while (e > 0) {
            if ((e & 1) == 1) {
                r = r * b % MOD;
            }
            b = b * b % MOD;
            e >>= 1;
        }
        return r;
    }
}
