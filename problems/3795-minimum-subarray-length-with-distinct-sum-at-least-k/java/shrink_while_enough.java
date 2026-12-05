class Solution {
    public int minLength(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        long distinctSum = 0;
        int best = Integer.MAX_VALUE;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (count.merge(nums[right], 1, Integer::sum) == 1) {
                distinctSum += nums[right]; // a new value
            }
            while (distinctSum >= k) { // shrink while it still works
                best = Math.min(best, right - left + 1);
                if (count.merge(nums[left], -1, Integer::sum) == 0) {
                    distinctSum -= nums[left]; // its last copy left
                }
                left++;
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
