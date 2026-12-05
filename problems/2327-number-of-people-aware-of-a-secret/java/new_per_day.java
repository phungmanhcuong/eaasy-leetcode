class Solution {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        final long mod = 1_000_000_007;
        long[] learned = new long[n + 1]; // learned[d]: people who learn the secret on day d
        learned[1] = 1;
        for (int d = 2; d <= n; d++) {
            for (int s = Math.max(1, d - forget + 1); s <= d - delay; s++) {
                learned[d] = (learned[d] + learned[s]) % mod; // people from day s are sharing today
            }
        }
        long aware = 0;
        for (int d = Math.max(1, n - forget + 1); d <= n; d++) {
            aware = (aware + learned[d]) % mod; // they have not forgotten yet
        }
        return (int) aware;
    }
}
