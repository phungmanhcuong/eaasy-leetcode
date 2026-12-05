class Solution {
    public int minOperations(String s, int k) {
        int n = s.length();
        long zeros = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') {
                zeros++;
            }
        }
        if (zeros == 0) {
            return 0;
        }
        long ones = n - zeros;
        for (long t = 1; t <= 2L * n + 2; t++) {
            long flips = t * k;
            if (flips < zeros || (flips - zeros) % 2 != 0) {
                continue; // not enough flips, or the parity is wrong
            }
            long zeroMax = t % 2 == 1 ? t : t - 1; // a 0 needs an odd count, at most t
            long oneMax = t % 2 == 0 ? t : t - 1; // a 1 needs an even count, at most t
            if (zeros * zeroMax + ones * oneMax >= flips) {
                return (int) t;
            }
        }
        return -1;
    }
}
