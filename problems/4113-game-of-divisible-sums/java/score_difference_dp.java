class Solution {
    public long maxDifference(int[] nums) {
        int n = nums.length;
        long[] diff = new long[n + 2]; // from i on: mover's score minus the other's
        for (int i = n - 1; i >= 0; i--) {
            long one = nums[i];
            long best = one % 3 == 0 ? one - diff[i + 1] : one + diff[i + 1]; // a multiple of 3 hands over the turn
            if (i + 1 < n) {
                long two = one + nums[i + 1];
                best = Math.max(best, two % 3 == 0 ? two - diff[i + 2] : two + diff[i + 2]);
            }
            diff[i] = best;
        }
        return diff[0];
    }
}
