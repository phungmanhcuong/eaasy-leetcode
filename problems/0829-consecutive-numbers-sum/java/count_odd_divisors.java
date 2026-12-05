class Solution {
    public int consecutiveNumbersSum(int n) {
        while (n % 2 == 0) {
            n /= 2; // factors of two do not matter
        }
        int divisors = 1;
        for (int p = 3; (long) p * p <= n; p += 2) {
            int exponent = 0;
            while (n % p == 0) {
                n /= p;
                exponent++;
            }
            divisors *= exponent + 1;
        }
        if (n > 1) {
            divisors *= 2; // one remaining prime factor
        }
        return divisors;
    }
}
