class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    /** Number of subarrays whose sum is at most `limit`. */
    private int atMost(int[] nums, int limit) {
        if (limit < 0) {
            return 0;
        }
        int count = 0;
        int sum = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > limit) {
                sum -= nums[left++];
            }
            count += right - left + 1; // every start in [left, right] works for this end
        }
        return count;
    }
}
