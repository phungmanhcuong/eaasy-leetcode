class Solution {
    public int missingNumber(int[] nums) {
        int res = nums.length; // start with n: the one index that the loop does not visit
        for (int i = 0; i < nums.length; i++) {
            res ^= i ^ nums[i]; // every number present cancels against its own value among 0..n
        }
        return res;
    }
}
