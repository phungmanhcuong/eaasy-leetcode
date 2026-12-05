class Solution {
    public int maxDigitRange(int[] nums) {
        int best = -1;
        int total = 0;
        for (int x : nums) {
            int hi = 0;
            int lo = 9;
            for (int v = x; v > 0; v /= 10) {
                hi = Math.max(hi, v % 10);
                lo = Math.min(lo, v % 10);
            }
            int range = hi - lo;
            if (range > best) {
                best = range; // a new largest range: start the sum again
                total = x;
            } else if (range == best) {
                total += x;
            }
        }
        return total;
    }
}
