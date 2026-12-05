class Solution {
    private int n;

    public int findIntegers(int n) {
        this.n = n;
        return 1 + extend(1); // 0, plus every valid number that starts with a 1 bit
    }

    /** Counts the valid numbers <= n whose binary form starts with the bits of x (x itself is valid). */
    private int extend(long x) {
        if (x > n) {
            return 0;
        }
        int count = 1; // x itself
        count += extend(x << 1); // append a 0: always allowed
        if ((x & 1) == 0) {
            count += extend(x << 1 | 1); // append a 1: only after a 0
        }
        return count;
    }
}
