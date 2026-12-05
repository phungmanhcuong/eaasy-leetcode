class Solution {
    private int[] a;
    private int[] shift; // 10^(digits of a[i]) mod k
    private int k;
    private byte[][] memo; // 0 unknown, 1 yes, 2 no

    public int[] concatenatedDivisibility(int[] nums, int k) {
        int n = nums.length;
        this.k = k;
        a = nums.clone();
        Arrays.sort(a); // try smaller numbers first
        shift = new int[n];
        for (int i = 0; i < n; i++) {
            int p = 1;
            for (int t = 0; t < String.valueOf(a[i]).length(); t++) {
                p = p * 10 % k;
            }
            shift[i] = p;
        }
        memo = new byte[1 << n][k];
        if (!can(0, 0)) {
            return new int[0];
        }
        int[] res = new int[n];
        int mask = 0;
        int r = 0;
        for (int pos = 0; pos < n; pos++) {
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 0) {
                    int nr = (r * shift[i] + a[i]) % k;
                    if (can(mask | 1 << i, nr)) { // the smallest number that keeps it possible
                        res[pos] = a[i];
                        mask |= 1 << i;
                        r = nr;
                        break;
                    }
                }
            }
        }
        return res;
    }

    /** Can the unused numbers follow a prefix with remainder r and end divisible by k? */
    private boolean can(int mask, int r) {
        if (mask == (1 << a.length) - 1) {
            return r == 0;
        }
        if (memo[mask][r] != 0) {
            return memo[mask][r] == 1;
        }
        boolean ok = false;
        for (int i = 0; i < a.length && !ok; i++) {
            if ((mask >> i & 1) == 0) {
                ok = can(mask | 1 << i, (r * shift[i] + a[i]) % k); // append a[i]
            }
        }
        memo[mask][r] = (byte) (ok ? 1 : 2);
        return ok;
    }
}
