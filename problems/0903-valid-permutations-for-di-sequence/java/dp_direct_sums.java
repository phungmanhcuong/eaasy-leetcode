class Solution {
    public int numPermsDISequence(String s) {
        final int mod = 1_000_000_007;
        int n = s.length();
        long[] ways = new long[n + 1];
        ways[0] = 1;
        for (int i = 1; i <= n; i++) {
            long[] next = new long[n + 1];
            for (int j = 0; j <= i; j++) { // rank of the new last element among i + 1 numbers
                long sum = 0;
                if (s.charAt(i - 1) == 'I') {
                    for (int p = 0; p < j; p++) { // the previous last element was smaller
                        sum += ways[p];
                    }
                } else {
                    for (int p = j; p < i; p++) { // the previous last element was larger (rank p + 1 after shifting)
                        sum += ways[p];
                    }
                }
                next[j] = sum % mod;
            }
            ways = next;
        }
        long total = 0;
        for (long w : ways) {
            total += w;
        }
        return (int) (total % mod);
    }
}
