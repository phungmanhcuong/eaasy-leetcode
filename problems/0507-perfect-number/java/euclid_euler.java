class Solution {
    public boolean checkPerfectNumber(int num) {
        // 2^p - 1 is prime for p = 2, 3, 5, 7, 13 (the next, p = 17, gives a number above 10^8)
        int[] exponents = {2, 3, 5, 7, 13};
        for (int p : exponents) {
            if ((1 << (p - 1)) * ((1 << p) - 1) == num) {
                return true; // 6, 28, 496, 8128, 33550336
            }
        }
        return false;
    }
}
