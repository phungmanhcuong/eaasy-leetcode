class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int lo = 0; // the capacity must hold the heaviest package
        int hi = 0; // with the total as capacity one day is enough
        for (int w : weights) {
            lo = Math.max(lo, w);
            hi += w;
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (daysNeeded(weights, mid) <= days) {
                hi = mid; // feasible: try a smaller ship
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private int daysNeeded(int[] weights, int capacity) {
        int needed = 1;
        int load = 0;
        for (int w : weights) {
            if (load + w > capacity) {
                needed++; // this package starts the next day
                load = 0;
            }
            load += w;
        }
        return needed;
    }
}
