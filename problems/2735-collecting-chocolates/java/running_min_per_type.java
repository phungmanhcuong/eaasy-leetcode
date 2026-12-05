class Solution {
    public long minCost(int[] nums, int x) {
        int n = nums.length;
        long[] cheapest = new long[n]; // the cheapest price each type has had so far
        for (int i = 0; i < n; i++) {
            cheapest[i] = nums[i];
        }
        long best = Long.MAX_VALUE;
        for (int k = 0; k < n; k++) { // k rotations in total
            long total = (long) k * x;
            for (int i = 0; i < n; i++) {
                cheapest[i] = Math.min(cheapest[i], nums[(i + k) % n]); // after k rotations type i costs this
                total += cheapest[i];
            }
            best = Math.min(best, total);
        }
        return best;
    }
}
