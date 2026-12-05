class Solution {
    public boolean isPalindrome(int x) {
        // a minus sign has no partner; a last digit 0 would need a first digit 0, true only for 0 itself
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int half = 0; // the lower digits of x, reversed
        while (x > half) {
            half = half * 10 + x % 10;
            x /= 10;
        }
        // even number of digits: both halves are equal; odd: drop the middle digit from `half`
        return x == half || x == half / 10;
    }
}
