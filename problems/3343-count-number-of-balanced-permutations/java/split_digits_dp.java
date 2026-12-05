class Solution {
    private static final long MOD = 1_000_000_007;

    public int countBalancedPermutations(String num) {
        int n = num.length();
        int[] count = new int[10];
        int total = 0;
        for (char c : num.toCharArray()) {
            count[c - '0']++;
            total += c - '0';
        }
        if (total % 2 == 1) {
            return 0; // the two halves can never have equal sums
        }
        int half = total / 2;
        int evens = (n + 1) / 2; // positions 0, 2, 4, ...
        long[] fact = new long[n + 1];
        long[] inv = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        inv[n] = pow(fact[n], MOD - 2);
        for (int i = n; i > 0; i--) {
            inv[i - 1] = inv[i] * i % MOD;
        }
        long[][] ways = new long[evens + 1][half + 1]; // ways[e][s]: e even positions used, their digit sum s
        ways[0][0] = 1;
        for (int d = 0; d <= 9; d++) {
            int c = count[d];
            long[][] next = new long[evens + 1][half + 1];
            for (int e = 0; e <= evens; e++) {
                for (int s = 0; s <= half; s++) {
                    if (ways[e][s] == 0) {
                        continue;
                    }
                    for (int k = 0; k <= c && e + k <= evens && s + k * d <= half; k++) { // k copies of d go to even spots
                        long w = ways[e][s] * inv[k] % MOD * inv[c - k] % MOD;
                        next[e + k][s + k * d] = (next[e + k][s + k * d] + w) % MOD;
                    }
                }
            }
            ways = next;
        }
        return (int) (ways[evens][half] * fact[evens] % MOD * fact[n - evens] % MOD);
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
