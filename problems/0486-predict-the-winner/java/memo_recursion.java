class Solution {
    private int[] nums;
    private Integer[][] memo;

    public boolean predictTheWinner(int[] nums) {
        this.nums = nums;
        memo = new Integer[nums.length][nums.length];
        return best(0, nums.length - 1) >= 0;
    }

    /** Best (own score - opponent's score) for the player to move when nums[i..j] remain. */
    private int best(int i, int j) {
        if (i == j) {
            return nums[i];
        }
        if (memo[i][j] != null) {
            return memo[i][j];
        }
        // whatever I take, the opponent then plays the same game on the rest: their advantage counts against me
        int res = Math.max(nums[i] - best(i + 1, j), nums[j] - best(i, j - 1));
        memo[i][j] = res;
        return res;
    }
}
