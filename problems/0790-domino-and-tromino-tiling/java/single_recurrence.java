class Solution {
    public int numTilings(int n) {
        final int mod = 1_000_000_007;
        if (n <= 2) {
            return n;
        }
        long a = 1; // f(i - 3), starting with f(0) = 1
        long b = 1; // f(i - 2)
        long c = 2; // f(i - 1)
        for (int i = 3; i <= n; i++) {
            long next = (2 * c + a) % mod;
            a = b;
            b = c;
            c = next;
        }
        return (int) c;
    }
}
