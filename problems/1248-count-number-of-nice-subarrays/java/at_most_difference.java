class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {
        if (k < 0) {
            return 0;
        }
        int count = 0;
        int odd = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            odd += nums[right] & 1;
            while (odd > k) {
                odd -= nums[left++] & 1;
            }
            count += right - left + 1;
        }
        return count;
    }
}
