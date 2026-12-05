class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        final long mod = 1_000_000_007;
        long lcm = (long) a / gcd(a, b) * b;
        long perPeriod = lcm / a + lcm / b - 1; // magical numbers in each block of length lcm
        long periods = n / perPeriod;
        long rest = n % perPeriod; // position inside the next block
        long value = 0; // the rest-th magical number counted from the start of a block
        long nextA = a;
        long nextB = b;
        for (long i = 0; i < rest; i++) { // merge the two progressions
            value = Math.min(nextA, nextB);
            if (nextA == value) {
                nextA += a;
            }
            if (nextB == value) {
                nextB += b;
            }
        }
        return (int) ((periods % mod * (lcm % mod) + value) % mod);
    }

    private int gcd(int x, int y) {
        return y == 0 ? x : gcd(y, x % y);
    }
}
