class Solution {
    private static final long MOD = 1_000_000_007;

    public int makeStringSorted(String s) {
        int n = s.length();
        long[] fact = new long[n + 1];
        long[] invFact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        invFact[n] = power(fact[n], MOD - 2);
        for (int i = n; i > 0; i--) {
            invFact[i - 1] = invFact[i] * i % MOD;
        }
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        long rank = 0;
        for (int i = 0; i < n; i++) { // fix the letters one position at a time
            int c = s.charAt(i) - 'a';
            int rest = n - i - 1;
            for (int smaller = 0; smaller < c; smaller++) { // put a smaller letter here instead
                if (count[smaller] == 0) {
                    continue;
                }
                count[smaller]--;
                long ways = fact[rest]; // arrangements of the remaining letters
                for (int x : count) {
                    ways = ways * invFact[x] % MOD; // equal letters are not told apart
                }
                rank = (rank + ways) % MOD;
                count[smaller]++;
            }
            count[c]--;
        }
        return (int) rank;
    }

    private long power(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = result * base % MOD;
            }
            base = base * base % MOD;
            exp >>= 1;
        }
        return result;
    }
}
