class Solution {
    public int findGCD(int[] nums) {
        int lo = Integer.MAX_VALUE;
        int hi = Integer.MIN_VALUE;
        for (int x : nums) {
            lo = Math.min(lo, x);
            hi = Math.max(hi, x);
        }
        while (lo != 0) { // Euclid: gcd(a, b) = gcd(b, a mod b)
            int t = hi % lo;
            hi = lo;
            lo = t;
        }
        return hi;
    }
}
