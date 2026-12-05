class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int budget = k; // flips still available for the current window (negative: window invalid)
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                budget--;
            }
            if (budget < 0) { // slide instead of shrinking: the window keeps its largest valid size
                if (nums[left++] == 0) {
                    budget++;
                }
            }
        }
        return nums.length - left;
    }
}
