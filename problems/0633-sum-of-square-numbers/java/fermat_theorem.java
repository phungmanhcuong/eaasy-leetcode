class Solution {
    public boolean judgeSquareSum(int c) {
        for (long p = 2; p * p <= c; p++) {
            if (c % p != 0) {
                continue;
            }
            int exponent = 0;
            while (c % p == 0) {
                c /= p;
                exponent++;
            }
            if (p % 4 == 3 && exponent % 2 == 1) {
                return false; // a prime 4k + 3 to an odd power
            }
        }
        return c % 4 != 3; // what is left is 1 or a single prime
    }
}
