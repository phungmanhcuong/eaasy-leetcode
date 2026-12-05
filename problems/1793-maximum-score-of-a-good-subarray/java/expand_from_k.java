class Solution {
    public int maximumScore(int[] nums, int k) {
        int n = nums.length;
        int left = k;
        int right = k;
        int low = nums[k]; // the smallest value in nums[left..right]
        int best = low;
        while (left > 0 || right < n - 1) {
            // grow toward the bigger neighbour: it lowers the minimum the least
            if (right == n - 1 || (left > 0 && nums[left - 1] >= nums[right + 1])) {
                left--;
                low = Math.min(low, nums[left]);
            } else {
                right++;
                low = Math.min(low, nums[right]);
            }
            best = Math.max(best, low * (right - left + 1));
        }
        return best;
    }
}
