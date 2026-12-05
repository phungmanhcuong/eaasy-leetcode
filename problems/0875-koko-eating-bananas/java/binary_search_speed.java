class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1;
        int hi = 0;
        for (int p : piles) {
            hi = Math.max(hi, p); // at the largest pile's size every pile takes one hour
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (hours(piles, mid) <= h) {
                hi = mid; // fast enough: try slower
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private long hours(int[] piles, int speed) {
        long total = 0;
        for (int p : piles) {
            total += (p + speed - 1) / speed; // ceiling of p / speed
        }
        return total;
    }
}
