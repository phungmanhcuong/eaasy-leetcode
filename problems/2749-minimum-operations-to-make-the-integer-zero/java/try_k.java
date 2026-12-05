class Solution {
    public int makeTheIntegerZero(int num1, int num2) {
        for (int k = 1; k <= 60; k++) {
            long left = num1 - (long) k * num2; // must be the sum of k powers of two
            if (left >= k && Long.bitCount(left) <= k) {
                return k;
            }
        }
        return -1;
    }
}
