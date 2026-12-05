class Solution {
    public int minimizedMaximum(int n, int[] quantities) {
        int lo = 1;
        int hi = 100_000;
        while (lo < hi) { // the smallest load that fits into n stores
            int mid = (lo + hi) / 2;
            long stores = 0;
            for (int q : quantities) {
                stores += (q + mid - 1) / mid; // stores needed for this product
            }
            if (stores <= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
