class Solution {
    public int nextBeautifulNumber(int n) {
        for (int x = n + 1; ; x++) {
            if (balanced(x)) {
                return x;
            }
        }
    }

    /** Every digit d appears exactly d times. */
    private boolean balanced(int x) {
        int[] count = new int[10];
        for (int v = x; v > 0; v /= 10) {
            count[v % 10]++;
        }
        for (int d = 0; d < 10; d++) {
            if (count[d] != 0 && count[d] != d) {
                return false;
            }
        }
        return true;
    }
}
