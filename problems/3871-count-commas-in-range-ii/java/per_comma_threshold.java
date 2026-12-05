class Solution {
    public long countCommas(long n) {
        long total = 0;
        for (long t = 1000; t <= n; t *= 1000) {
            total += n - t + 1; // numbers from t to n have this comma
        }
        return total;
    }
}
