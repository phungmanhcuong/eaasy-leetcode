class Solution {
    public long countSubarrays(int[] nums, long k) {
        long count = 0;
        long sum = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum * (right - left + 1) >= k) {
                sum -= nums[left++]; // too big: drop numbers from the left
            }
            count += right - left + 1; // every start from left to right works
        }
        return count;
    }
}
