class Solution {
    public boolean threeFibonacciSum(int n) {
        if (n % 2 != 0) {
            return false; // the sum is always 2 * F(i + 2)
        }
        long half = n / 2;
        long a = 1;
        long b = 2; // F(2) = 1, F(3) = 2, ...
        if (half == 1) {
            return true;
        }
        while (b < half) {
            long c = a + b;
            a = b;
            b = c;
        }
        return b == half;
    }
}
