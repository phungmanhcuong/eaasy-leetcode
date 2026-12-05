class Solution {
    public boolean isPowerOfThree(int n) {
        if (n <= 0) {
            return false;
        }
        while (n % 3 == 0) {
            n /= 3; // strip one factor 3
        }
        return n == 1; // nothing but threes was in it
    }
}
