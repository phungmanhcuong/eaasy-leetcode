class Solution {
    public int largestPalindrome(int n) {
        if (n == 1) {
            return 9; // 9 = 3 x 3 is the largest one-digit product that is a palindrome
        }
        long pow = 1;
        for (int i = 0; i < n; i++) {
            pow *= 10;
        }
        // factors (pow - x) and (pow - y): product = pow * (pow - (x + y)) + x * y
        for (long a = 2; a < pow; a++) { // a = x + y; a small sum means a large palindrome
            long upper = pow - a; // the left half of the palindrome
            long lower = reverse(upper, n); // the right half must be its mirror image, and equal x * y
            long disc = a * a - 4 * lower; // x and y are the roots of t^2 - a t + lower = 0
            if (disc < 0) {
                continue;
            }
            long root = (long) Math.sqrt((double) disc);
            while (root * root > disc) {
                root--;
            }
            while ((root + 1) * (root + 1) <= disc) {
                root++;
            }
            if (root * root == disc) { // integer roots: the factors exist
                return (int) ((upper % 1337 * (pow % 1337) + lower) % 1337);
            }
        }
        return -1;
    }

    /** The digits of an n-digit number in reverse order. */
    private long reverse(long x, int n) {
        long r = 0;
        for (int i = 0; i < n; i++) {
            r = r * 10 + x % 10;
            x /= 10;
        }
        return r;
    }
}
