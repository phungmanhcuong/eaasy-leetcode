class Solution {
    public int countOrders(int n) {
        final long mod = 1_000_000_007;
        long ways = 1;
        for (long i = 2; i <= n; i++) {
            long slots = 2 * i - 1; // gaps in a sequence of 2(i - 1) events
            // choose two of the slots (with repetition) for P_i before D_i
            ways = ways * (slots * (slots + 1) / 2 % mod) % mod;
        }
        return (int) ways;
    }
}
