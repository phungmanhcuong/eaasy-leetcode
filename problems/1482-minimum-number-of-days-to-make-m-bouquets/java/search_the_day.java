class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length) {
            return -1; // not enough flowers in total
        }
        int lo = Integer.MAX_VALUE;
        int hi = 0;
        for (int d : bloomDay) {
            lo = Math.min(lo, d);
            hi = Math.max(hi, d);
        }
        while (lo < hi) { // find the first day that works
            int mid = lo + (hi - lo) / 2;
            if (bouquets(bloomDay, mid, k) >= m) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** How many bouquets of k neighbouring bloomed flowers can be made on `day`. */
    private int bouquets(int[] bloomDay, int day, int k) {
        int count = 0;
        int run = 0;
        for (int d : bloomDay) {
            run = d <= day ? run + 1 : 0;
            if (run == k) {
                count++;
                run = 0; // these flowers are used up
            }
        }
        return count;
    }
}
