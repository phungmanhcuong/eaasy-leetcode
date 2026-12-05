class Solution {
    public int minTime(String s, int[] order, int k) {
        int n = s.length();
        if ((long) n * (n + 1) / 2 < k) {
            return -1; // even all substrings are not enough
        }
        int lo = 0;
        int hi = n - 1;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (withStar(order, n, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Substrings containing a star after stars are placed at times 0..t. */
    private long withStar(int[] order, int n, int t) {
        boolean[] star = new boolean[n];
        for (int i = 0; i <= t; i++) {
            star[order[i]] = true;
        }
        long total = (long) n * (n + 1) / 2;
        long run = 0; // length of the current star-free gap
        for (int i = 0; i < n; i++) {
            run = star[i] ? 0 : run + 1;
            total -= run; // star-free substrings ending at i
        }
        return total;
    }
}
