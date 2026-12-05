class Solution {
    public int consecutiveNumbersSum(int n) {
        int ways = 0;
        // k terms starting at a: n = k * a + k (k - 1) / 2, with a >= 1
        for (long k = 1; k * (k - 1) / 2 < n; k++) {
            if ((n - k * (k - 1) / 2) % k == 0) {
                ways++;
            }
        }
        return ways;
    }
}
