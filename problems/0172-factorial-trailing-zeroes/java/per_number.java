class Solution {
    public int trailingZeroes(int n) {
        int count = 0;
        for (int m = 5; m <= n; m += 5) {
            for (int x = m; x % 5 == 0; x /= 5) {
                count++; // one factor 5 of m
            }
        }
        return count;
    }
}
