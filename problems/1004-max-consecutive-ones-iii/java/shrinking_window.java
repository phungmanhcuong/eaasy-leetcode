class Solution {
    public int longestOnes(int[] nums, int k) {
        int best = 0;
        int zeros = 0; // zeros inside the window: the flips it needs
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeros++;
            }
            while (zeros > k) { // over budget: give up elements on the left
                if (nums[left++] == 0) {
                    zeros--;
                }
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
