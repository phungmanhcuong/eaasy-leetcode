class Solution {
    private static final long MOD = 1_000_000_007;

    public int numberOfWays(String s, String t, long k) {
        int n = s.length();
        // where does t appear in s + s (without the last letter)? each start p is one good rotation
        String text = s + s.substring(0, n - 1);
        int[] fail = new int[n]; // KMP failure function of t
        for (int i = 1, j = 0; i < n; i++) {
            while (j > 0 && t.charAt(i) != t.charAt(j)) {
                j = fail[j - 1];
            }
            if (t.charAt(i) == t.charAt(j)) {
                j++;
            }
            fail[i] = j;
        }
        boolean zeroGood = false; // rotation by 0 (s itself) equals t
        long otherGood = 0; // good rotations by 1..n-1
        for (int i = 0, j = 0; i < text.length(); i++) {
            while (j > 0 && text.charAt(i) != t.charAt(j)) {
                j = fail[j - 1];
            }
            if (text.charAt(i) == t.charAt(j)) {
                j++;
            }
            if (j == n) {
                int start = i - n + 1;
                if (start == 0) {
                    zeroGood = true;
                } else {
                    otherGood++;
                }
                j = fail[j - 1];
            }
        }
        long sign = k % 2 == 0 ? 1 : MOD - 1; // (-1)^k
        long all = pow(n - 1, k); // (n - 1)^k sequences in total
        long inv = pow(n, MOD - 2); // dividing by n
        long toZero = (all + (n - 1) * sign) % MOD * inv % MOD; // sequences ending at rotation 0
        long toOther = (all - sign + MOD) % MOD * inv % MOD; // sequences ending at any one other rotation
        return (int) (((zeroGood ? toZero : 0) + otherGood % MOD * toOther) % MOD);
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
