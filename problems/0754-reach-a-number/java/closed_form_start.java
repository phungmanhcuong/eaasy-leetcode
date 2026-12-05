class Solution {
    public int reachNumber(int target) {
        long t = Math.abs((long) target);
        // smallest k with k (k + 1) / 2 >= t
        long k = (long) Math.ceil((Math.sqrt(8.0 * t + 1) - 1) / 2);
        while (k * (k + 1) / 2 < t) {
            k++; // guard against floating-point rounding
        }
        while (k > 0 && (k - 1) * k / 2 >= t) {
            k--;
        }
        long excess = k * (k + 1) / 2 - t;
        if (excess % 2 == 0) {
            return (int) k;
        }
        // the next step adds k + 1: it changes the parity only if k + 1 is odd
        return (int) (k % 2 == 0 ? k + 1 : k + 2);
    }
}
