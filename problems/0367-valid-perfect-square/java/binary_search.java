class Solution {
    public boolean isPerfectSquare(int num) {
        long lo = 1;
        long hi = num;
        while (lo <= hi) {
            long mid = (lo + hi) >>> 1;
            long square = mid * mid; // long: mid can be up to 2^31 - 1
            if (square == num) {
                return true;
            }
            if (square < num) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return false;
    }
}
