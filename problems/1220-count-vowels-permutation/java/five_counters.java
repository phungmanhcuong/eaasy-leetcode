class Solution {
    public int countVowelPermutation(int n) {
        final long mod = 1_000_000_007;
        long a = 1; // strings of the current length that end with each vowel
        long e = 1;
        long i = 1;
        long o = 1;
        long u = 1;
        for (int len = 2; len <= n; len++) {
            long na = (e + i + u) % mod; // a may follow e, i, u
            long ne = (a + i) % mod; // e may follow a, i
            long ni = (e + o) % mod; // i may follow e, o
            long no = i; // o may follow i
            long nu = (i + o) % mod; // u may follow i, o
            a = na;
            e = ne;
            i = ni;
            o = no;
            u = nu;
        }
        return (int) ((a + e + i + o + u) % mod);
    }
}
