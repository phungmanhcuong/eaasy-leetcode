class Solution {
    public int monotoneIncreasingDigits(int n) {
        int length = Integer.toString(n).length();
        long res = 0;
        long ones = 0;
        for (int i = 0; i < length; i++) {
            ones = ones * 10 + 1; // 11...1 with `length` digits
        }
        // position by position: res holds the digits chosen so far (as a full-length number padded with zeros)
        for (int i = 0; i < length; i++) {
            // adding `ones` raises the current digit and all later digits by one (keeping them monotone)
            while (res % 10 < 9 && res + ones <= n) {
                res += ones;
            }
            ones /= 10; // the next position: 1 repeated over the remaining digits
        }
        return (int) res;
    }
}
