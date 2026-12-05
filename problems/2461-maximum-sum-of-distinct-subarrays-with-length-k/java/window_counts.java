class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        long sum = 0;
        long best = 0;
        for (int i = 0; i < nums.length; i++) {
            count.merge(nums[i], 1, Integer::sum);
            sum += nums[i];
            if (i >= k) { // the number at i - k leaves the window
                int out = nums[i - k];
                sum -= out;
                if (count.merge(out, -1, Integer::sum) == 0) {
                    count.remove(out);
                }
            }
            if (i >= k - 1 && count.size() == k) { // k different values
                best = Math.max(best, sum);
            }
        }
        return best;
    }
}
