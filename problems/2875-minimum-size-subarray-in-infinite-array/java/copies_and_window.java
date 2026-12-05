class Solution {
    public int minSizeSubarray(int[] nums, int target) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        long copies = target / total; // whole rounds of the array
        long rest = target % total; // must come from part of one round (wrapping around)
        if (rest == 0) {
            return (int) (copies * n);
        }
        int best = Integer.MAX_VALUE;
        long sum = 0;
        int left = 0;
        for (int right = 0; right < 2 * n; right++) { // nums + nums covers every wrap-around window
            sum += nums[right % n];
            while (sum > rest) {
                sum -= nums[left % n];
                left++;
            }
            if (sum == rest) {
                best = Math.min(best, right - left + 1);
            }
        }
        return best == Integer.MAX_VALUE ? -1 : (int) (copies * n + best);
    }
}
