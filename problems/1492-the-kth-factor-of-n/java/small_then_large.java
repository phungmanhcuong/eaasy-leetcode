class Solution {
    public int kthFactor(int n, int k) {
        int d = 1;
        for (; d * d <= n; d++) { // small divisors, in increasing order
            if (n % d == 0 && --k == 0) {
                return d;
            }
        }
        // d is now just past the square root; walk back through the large divisors n / d in increasing order
        for (d = d - 1; d >= 1; d--) {
            if (n % d == 0 && d * d != n && --k == 0) { // a square root is not counted twice
                return n / d;
            }
        }
        return -1;
    }
}
