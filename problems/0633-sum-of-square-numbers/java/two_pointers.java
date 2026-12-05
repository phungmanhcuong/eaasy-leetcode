class Solution {
    public boolean judgeSquareSum(int c) {
        long a = 0;
        long b = (long) Math.sqrt(c);
        while (b * b > c) {
            b--; // guard against a rounded-up square root
        }
        while (a <= b) {
            long sum = a * a + b * b; // long: the sum can exceed the int range
            if (sum == c) {
                return true;
            }
            if (sum < c) {
                a++; // too small: only a larger a can help
            } else {
                b--; // too large: only a smaller b can help
            }
        }
        return false;
    }
}
