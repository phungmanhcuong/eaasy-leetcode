class Solution {
    public int longestNiceSubarray(int[] nums) {
        int used = 0; // bits used by the window (each by exactly one number)
        int left = 0;
        int best = 0;
        for (int right = 0; right < nums.length; right++) {
            while ((used & nums[right]) != 0) {
                used ^= nums[left++]; // remove the leftmost number's bits
            }
            used |= nums[right];
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
