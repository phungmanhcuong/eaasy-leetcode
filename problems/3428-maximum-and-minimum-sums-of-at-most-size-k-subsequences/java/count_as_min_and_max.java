class Solution {
    private static final long MOD = 1_000_000_007L;

    public int minMaxSums(int[] nums, int k) {
        int n = nums.length;
        int[] a = nums.clone();
        Arrays.sort(a);
        long[] fact = new long[n + 1];
        long[] inv = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        inv[n] = power(fact[n], MOD - 2);
        for (int i = n; i > 0; i--) {
            inv[i - 1] = inv[i] * i % MOD;
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            long asMax = 0; // subsequences where a[i] is the max: pick up to k - 1 from the i before it
            for (int j = 0; j <= Math.min(k - 1, i); j++) {
                asMax += fact[i] * inv[j] % MOD * inv[i - j] % MOD;
            }
            int after = n - 1 - i;
            long asMin = 0; // ... the min: pick up to k - 1 from the numbers after it
            for (int j = 0; j <= Math.min(k - 1, after); j++) {
                asMin += fact[after] * inv[j] % MOD * inv[after - j] % MOD;
            }
            total = (total + (long) a[i] % MOD * ((asMax + asMin) % MOD)) % MOD;
        }
        return (int) total;
    }

    private long power(long base, long exp) {
        long r = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                r = r * base % MOD;
            }
            base = base * base % MOD;
            exp >>= 1;
        }
        return r;
    }
}
