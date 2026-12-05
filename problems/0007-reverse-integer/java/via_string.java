class Solution {
    public int reverse(int x) {
        // widen to long first: Math.abs(Integer.MIN_VALUE) is still negative in int
        String digits = new StringBuilder(Long.toString(Math.abs((long) x))).reverse().toString();
        long res = Long.parseLong(digits);
        if (x < 0) {
            res = -res;
        }
        return res < Integer.MIN_VALUE || res > Integer.MAX_VALUE ? 0 : (int) res;
    }
}
