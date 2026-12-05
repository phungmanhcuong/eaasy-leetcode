class Solution {
    public int wiggleMaxLength(int[] nums) {
        int up = 1; // longest wiggle subsequence so far whose last step is a rise
        int down = 1; // ... whose last step is a fall
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                up = down + 1; // a rise extends a sequence that ended with a fall
            } else if (nums[i] < nums[i - 1]) {
                down = up + 1; // a fall extends a sequence that ended with a rise
            }
        }
        return Math.max(up, down);
    }
}
