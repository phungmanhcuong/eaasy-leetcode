class Solution {
    public int beautifulPartitions(String s, int k, int minLength) {
        final long mod = 1_000_000_007;
        int n = s.length();
        if (!prime(s.charAt(0)) || prime(s.charAt(n - 1))) {
            return 0; // every part must start prime and end non-prime
        }
        boolean[] cut = new boolean[n + 1]; // a part may end right before index i
        for (int i = 1; i <= n; i++) {
            cut[i] = !prime(s.charAt(i - 1)) && (i == n || prime(s.charAt(i)));
        }
        long[] prev = new long[n + 1]; // ways with j - 1 parts ending exactly at each cut
        prev[0] = 1;
        for (int j = 1; j <= k; j++) {
            long[] cur = new long[n + 1];
            long running = 0; // ways[j - 1][p] over cut points p <= i - minLength
            for (int i = 1; i <= n; i++) {
                int p = i - minLength;
                if (p >= 0 && (p == 0 || cut[p])) {
                    running = (running + prev[p]) % mod;
                }
                if (cut[i]) {
                    cur[i] = running;
                }
            }
            prev = cur;
        }
        return (int) prev[n];
    }

    private boolean prime(char c) {
        return c == '2' || c == '3' || c == '5' || c == '7';
    }
}
