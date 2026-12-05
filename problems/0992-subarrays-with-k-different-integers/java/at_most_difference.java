class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    /** Number of subarrays with at most `limit` different values. */
    private int atMost(int[] nums, int limit) {
        int[] count = new int[nums.length + 1]; // values are between 1 and n
        int distinct = 0;
        int left = 0;
        int total = 0;
        for (int right = 0; right < nums.length; right++) {
            if (count[nums[right]]++ == 0) {
                distinct++;
            }
            while (distinct > limit) {
                if (--count[nums[left++]] == 0) {
                    distinct--;
                }
            }
            total += right - left + 1; // every start in [left, right] gives a valid subarray ending here
        }
        return total;
    }
}
