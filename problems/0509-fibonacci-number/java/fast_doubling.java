class Solution {
    public int fib(int n) {
        return pair(n)[0];
    }

    /** Returns {F(k), F(k + 1)}. */
    private int[] pair(int k) {
        if (k == 0) {
            return new int[] {0, 1};
        }
        int[] half = pair(k / 2);
        int a = half[0]; // F(m)
        int b = half[1]; // F(m + 1), with m = k / 2
        int even = a * (2 * b - a); // F(2m)
        int odd = a * a + b * b; // F(2m + 1)
        return k % 2 == 0 ? new int[] {even, odd} : new int[] {odd, even + odd};
    }
}
