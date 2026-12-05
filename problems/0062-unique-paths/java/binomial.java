class Solution {
    public int uniquePaths(int m, int n) {
        int total = m + n - 2; // moves in every path
        int k = Math.min(m, n) - 1; // choose which of them go in the shorter direction
        long res = 1;
        for (int i = 1; i <= k; i++) {
            // multiply first, then divide: the product of i consecutive numbers is divisible by i!
            res = res * (total - k + i) / i;
        }
        return (int) res;
    }
}
