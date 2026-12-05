class Solution {
    public int minimizeSet(int divisor1, int divisor2, int uniqueCnt1, int uniqueCnt2) {
        long lcm = (long) divisor1 / gcd(divisor1, divisor2) * divisor2;
        long lo = 1;
        long hi = 10_000_000_000L;
        while (lo < hi) { // the smallest x that leaves enough numbers for both arrays
            long x = (lo + hi) / 2;
            long for1 = x - x / divisor1; // numbers arr1 may use
            long for2 = x - x / divisor2;
            long forAny = x - x / lcm; // numbers at least one array may use
            if (for1 >= uniqueCnt1 && for2 >= uniqueCnt2 && forAny >= (long) uniqueCnt1 + uniqueCnt2) {
                hi = x;
            } else {
                lo = x + 1;
            }
        }
        return (int) lo;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
