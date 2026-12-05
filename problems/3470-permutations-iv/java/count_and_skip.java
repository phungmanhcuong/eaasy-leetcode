class Solution {
    private static final long CAP = 2_000_000_000_000_000L; // larger than any k

    public int[] permute(int n, long k) {
        long[] fact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] > CAP / i ? CAP : fact[i - 1] * i; // stop growing past CAP
        }
        boolean[] used = new boolean[n + 1];
        int odd = (n + 1) / 2;
        int even = n / 2;
        int[] res = new int[n];
        int lastParity = -1; // -1: no number placed yet
        for (int pos = 0; pos < n; pos++) {
            boolean placed = false;
            for (int x = 1; x <= n && !placed; x++) {
                if (used[x] || x % 2 == lastParity) {
                    continue; // neighbours must have different parity
                }
                int o = odd - (x % 2);
                int e = even - (1 - x % 2);
                long ways = arrangements(o, e, 1 - x % 2, fact); // the rest must start with the other parity
                if (k > ways) {
                    k -= ways; // skip every arrangement starting this way
                } else {
                    res[pos] = x;
                    used[x] = true;
                    odd = o;
                    even = e;
                    lastParity = x % 2;
                    placed = true;
                }
            }
            if (!placed) {
                return new int[0]; // fewer than k arrangements
            }
        }
        return res;
    }

    /** Alternating orders of o odd and e even numbers that start with the given parity (1 = odd). */
    private long arrangements(int o, int e, int startParity, long[] fact) {
        int first = startParity == 1 ? o : e;
        int second = startParity == 1 ? e : o;
        if (first != second && first != second + 1) {
            return 0;
        }
        double check = (double) fact[o] * fact[e];
        return check >= CAP ? CAP : fact[o] * fact[e];
    }
}
