class Solution {
    public long maxRunTime(int n, int[] batteries) {
        long total = 0;
        for (int b : batteries) {
            total += b;
        }
        long lo = 0;
        long hi = total / n;
        while (lo < hi) { // the longest time that works
            long mid = (lo + hi + 1) / 2;
            long usable = 0;
            for (int b : batteries) {
                usable += Math.min(b, mid); // a battery runs one computer at a time, so at most mid minutes
            }
            if (usable >= n * mid) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }
}
