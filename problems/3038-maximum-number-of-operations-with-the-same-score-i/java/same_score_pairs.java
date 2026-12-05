class Solution {
    public int maxOperations(int[] nums) {
        int score = nums[0] + nums[1]; // the first operation sets the score
        int ops = 0;
        for (int i = 0; i + 1 < nums.length && nums[i] + nums[i + 1] == score; i += 2) {
            ops++;
        }
        return ops;
    }
}
