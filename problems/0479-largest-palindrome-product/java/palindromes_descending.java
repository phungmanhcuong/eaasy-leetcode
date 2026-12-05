class Solution {
    public int largestPalindrome(int n) {
        if (n == 1) {
            return 9;
        }
        long max = 1;
        for (int i = 0; i < n; i++) {
            max *= 10;
        }
        max--; // the largest n-digit number
        long min = max / 10 + 1; // the smallest
        for (long left = max; left >= min; left--) {
            long pal = left; // append the mirror image of the left half
            for (long t = left; t > 0; t /= 10) {
                pal = pal * 10 + t % 10;
            }
            for (long x = max; x * x >= pal; x--) { // the larger factor is at least sqrt(pal)
                if (pal % x == 0 && pal / x >= min) {
                    return (int) (pal % 1337);
                }
            }
        }
        return -1;
    }
}
