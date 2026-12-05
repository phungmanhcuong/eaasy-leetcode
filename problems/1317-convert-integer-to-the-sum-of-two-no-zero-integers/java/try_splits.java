class Solution {
    public int[] getNoZeroIntegers(int n) {
        for (int a = 1; a < n; a++) {
            if (noZero(a) && noZero(n - a)) {
                return new int[] {a, n - a};
            }
        }
        return new int[0]; // not reached: a split always exists
    }

    private boolean noZero(int x) {
        for (; x > 0; x /= 10) {
            if (x % 10 == 0) {
                return false;
            }
        }
        return true;
    }
}
