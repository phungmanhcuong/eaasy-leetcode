class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        int best = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            int c = count.merge(nums[right], 1, Integer::sum);
            while (c > k) { // too many copies of the new number
                count.merge(nums[left], -1, Integer::sum);
                if (nums[left] == nums[right]) {
                    c--;
                }
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
