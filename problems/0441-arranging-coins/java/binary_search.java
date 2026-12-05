class Solution {
    public int arrangeCoins(int n) {
        long lo = 0;
        long hi = n; // largest k with k (k + 1) / 2 <= n
        while (lo < hi) {
            long mid = (lo + hi + 1) / 2; // upper middle: the loop moves lo up to mid
            if (mid * (mid + 1) / 2 <= n) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return (int) lo;
    }
}
