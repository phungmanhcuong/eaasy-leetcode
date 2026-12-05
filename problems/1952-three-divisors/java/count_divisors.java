class Solution {
    public boolean isThree(int n) {
        int count = 0;
        for (int d = 1; d * d <= n; d++) {
            if (n % d == 0) {
                count += d * d == n ? 1 : 2; // d and n / d
            }
        }
        return count == 3;
    }
}
