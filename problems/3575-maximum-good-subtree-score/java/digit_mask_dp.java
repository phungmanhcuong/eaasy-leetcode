class Solution {
    public int goodSubtreeSum(int[] vals, int[] par) {
        final long mod = 1_000_000_007L;
        int n = vals.length;
        List<List<Integer>> kids = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            kids.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            kids.get(par[i]).add(i);
        }
        int[] order = new int[n]; // BFS order: parents before children
        int len = 0;
        order[len++] = 0;
        for (int i = 0; i < len; i++) {
            for (int c : kids.get(order[i])) {
                order[len++] = c;
            }
        }
        long[][] best = new long[n][]; // best[v][mask]: largest sum using exactly the digits in mask (-1: none)
        long total = 0;
        for (int idx = n - 1; idx >= 0; idx--) {
            int v = order[idx];
            long[] cur = new long[1024];
            Arrays.fill(cur, -1);
            cur[0] = 0;
            for (int c : kids.get(v)) {
                cur = merge(cur, best[c]);
            }
            int own = digits(vals[v]);
            if (own != -1) { // v's own digits are all different
                long[] with = cur.clone();
                for (int m = 0; m < 1024; m++) {
                    if (cur[m] >= 0 && (m & own) == 0) {
                        with[m | own] = Math.max(with[m | own], cur[m] + vals[v]);
                    }
                }
                cur = with;
            }
            best[v] = cur;
            long top = 0;
            for (long x : cur) {
                top = Math.max(top, x);
            }
            total = (total + top) % mod;
        }
        return (int) total;
    }

    /** Combine two independent groups: their digit sets must not overlap. */
    private long[] merge(long[] a, long[] b) {
        long[] r = new long[1024];
        Arrays.fill(r, -1);
        for (int m = 0; m < 1024; m++) {
            for (int s = m; ; s = (s - 1) & m) { // every way to split m into s and m - s
                if (a[s] >= 0 && b[m ^ s] >= 0) {
                    r[m] = Math.max(r[m], a[s] + b[m ^ s]);
                }
                if (s == 0) {
                    break;
                }
            }
        }
        return r;
    }

    /** The set of digits of x, or -1 if some digit repeats. */
    private int digits(int x) {
        int mask = 0;
        for (; x > 0; x /= 10) {
            int bit = 1 << (x % 10);
            if ((mask & bit) != 0) {
                return -1;
            }
            mask |= bit;
        }
        return mask;
    }
}
