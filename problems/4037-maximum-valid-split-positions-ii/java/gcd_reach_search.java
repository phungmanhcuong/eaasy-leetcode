class Solution {
    private int[][] table; // table[p][i] = gcd of nums[i .. i + 2^p - 1]
    private int[] lg;

    public int maxValidSplits(int[] nums) {
        int n = nums.length;
        lg = new int[n + 1];
        for (int i = 2; i <= n; i++) {
            lg[i] = lg[i / 2] + 1;
        }
        table = new int[lg[n] + 1][];
        table[0] = nums.clone();
        for (int p = 1; p <= lg[n]; p++) {
            table[p] = new int[n - (1 << p) + 1];
            for (int i = 0; i + (1 << p) <= n; i++) {
                table[p][i] = gcd(table[p - 1][i], table[p - 1][i + (1 << (p - 1))]);
            }
        }
        int best = score(n, -1); // remove nothing
        for (int skip = 0; skip < n; skip++) {
            best = Math.max(best, score(n, skip));
        }
        return best;
    }

    private int range(int l, int r) { // gcd of nums[l .. r], 0 if empty
        if (l > r) {
            return 0;
        }
        int p = lg[r - l + 1];
        return gcd(table[p][l], table[p][r - (1 << p) + 1]);
    }

    private int without(int l, int r, int skip) { // gcd of nums[l .. r] leaving out index skip
        if (skip < l || skip > r) {
            return range(l, r);
        }
        return gcd(range(l, skip - 1), range(skip + 1, r));
    }

    private int score(int n, int skip) {
        int m = skip < 0 ? n : n - 1;
        if (m < 2) {
            return 0;
        }
        int whole = without(0, n - 1, skip);
        int lo = 0;
        int hi = m - 1;
        while (lo < hi) { // first a whose prefix arr[0 .. a] already has gcd = whole
            int mid = (lo + hi) / 2;
            if (without(0, idx(mid, skip), skip) == whole) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        int first = lo;
        lo = 0;
        hi = m - 1;
        while (lo < hi) { // last b whose suffix arr[b ..] still has gcd = whole
            int mid = (lo + hi + 1) / 2;
            if (without(idx(mid, skip), n - 1, skip) == whole) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return Math.max(0, lo - first); // splits after positions first .. lo - 1
    }

    private int idx(int a, int skip) { // position in nums of arr[a]
        return skip >= 0 && a >= skip ? a + 1 : a;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
