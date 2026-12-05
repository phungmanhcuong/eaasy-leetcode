class Solution {
    public int longestSubarray(int[] nums) {
        int left = 0;
        int zeros = 0;
        int best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeros++;
            }
            while (zeros > 1) { // too many zeros: shrink from the left
                if (nums[left++] == 0) {
                    zeros--;
                }
            }
            best = Math.max(best, right - left); // window length minus the one deleted element
        }
        return best;
    }
}
