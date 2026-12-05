class Solution {
    public int[] leftRightDifference(int[] nums) {
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        int[] res = new int[nums.length];
        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            int right = total - left - nums[i];
            res[i] = Math.abs(left - right);
            left += nums[i];
        }
        return res;
    }
}
