class Solution {
    public int numPermsDISequence(String s) {
        final int mod = 1_000_000_007;
        int n = s.length();
        // ways[j]: arrangements of the first i + 1 numbers that obey s[0..i) and whose last element
        // is the (j + 1)-th smallest of the numbers used
        long[] ways = new long[n + 1];
        ways[0] = 1;
        for (int i = 1; i <= n; i++) {
            long[] next = new long[n + 1];
            if (s.charAt(i - 1) == 'I') {
                long sum = 0; // previous ranks strictly below the new rank
                for (int j = 0; j <= i; j++) {
                    next[j] = sum;
                    sum = (sum + ways[j]) % mod;
                }
            } else {
                long sum = 0; // previous ranks at or above the new rank (they shift up by one)
                for (int j = i - 1; j >= 0; j--) {
                    sum = (sum + ways[j]) % mod;
                    next[j] = sum;
                }
            }
            ways = next;
        }
        long total = 0;
        for (long w : ways) {
            total = (total + w) % mod;
        }
        return (int) total;
    }
}
