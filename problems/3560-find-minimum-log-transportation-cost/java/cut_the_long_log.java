class Solution {
    public long minCuttingCost(int n, int m, int k) {
        long cost = 0;
        for (long len : new long[] {n, m}) {
            if (len > k) {
                cost += (long) k * (len - k); // one cut: k and the rest
            }
        }
        return cost;
    }
}
