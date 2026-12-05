class Solution {
    public int[] runningSum(int[] nums) {
        int[] res = new int[nums.length];
        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
            res[i] = total; // sum of nums[0..i]
        }
        return res;
    }
}
