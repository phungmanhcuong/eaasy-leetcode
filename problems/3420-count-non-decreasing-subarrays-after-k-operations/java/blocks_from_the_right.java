class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        long[] leader = new long[n]; // blocks of the window, left to right: running-max value and size
        long[] size = new long[n];
        int head = n;
        int tail = n; // blocks live in [head, tail)
        long cost = 0; // steps needed to make the window non-decreasing
        long count = 0;
        int r = n - 1;
        for (int l = n - 1; l >= 0; l--) {
            long lead = nums[l];
            long sz = 1;
            while (head < tail && leader[head] <= lead) { // nums[l] is now the running max of this block
                cost += (lead - leader[head]) * size[head];
                sz += size[head];
                head++;
            }
            head--;
            leader[head] = lead;
            size[head] = sz;
            while (cost > k) { // drop nums[r] from the right
                cost -= leader[tail - 1] - nums[r];
                if (--size[tail - 1] == 0) {
                    tail--;
                }
                r--;
            }
            count += r - l + 1; // every right end from l to r works
        }
        return count;
    }
}
