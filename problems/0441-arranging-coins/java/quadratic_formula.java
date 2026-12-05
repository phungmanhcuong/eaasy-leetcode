class Solution {
    public int arrangeCoins(int n) {
        // k^2 + k - 2n <= 0  =>  k <= (-1 + sqrt(1 + 8n)) / 2
        long k = (long) ((Math.sqrt(8.0 * n + 1) - 1) / 2);
        // guard against a floating-point result that is off by one
        while (k * (k + 1) / 2 > n) {
            k--;
        }
        while ((k + 1) * (k + 2) / 2 <= n) {
            k++;
        }
        return (int) k;
    }
}
