class Solution {
    private static final long MOD = 1_000_000_007;

    public int countAnagrams(String s) {
        int n = s.length();
        long[] fact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        long result = 1;
        for (String w : s.split(" ")) {
            int[] count = new int[26];
            for (char c : w.toCharArray()) {
                count[c - 'a']++;
            }
            long ways = fact[w.length()]; // all orders of the letters...
            for (int c : count) {
                ways = ways * power(fact[c], MOD - 2) % MOD; // ...divided by the orders of equal letters
            }
            result = result * ways % MOD;
        }
        return (int) result;
    }

    private long power(long b, long e) {
        long r = 1;
        for (b %= MOD; e > 0; e >>= 1, b = b * b % MOD) {
            if ((e & 1) == 1) {
                r = r * b % MOD;
            }
        }
        return r;
    }
}
