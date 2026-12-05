class Solution {
    public int commonFactors(int a, int b) {
        int g = gcd(a, b); // common factors are exactly the divisors of the gcd
        int count = 0;
        for (int d = 1; d * d <= g; d++) {
            if (g % d == 0) {
                count += d * d == g ? 1 : 2; // d and g / d
            }
        }
        return count;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
