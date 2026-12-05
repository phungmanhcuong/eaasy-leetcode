class Solution {
    public long[] findPrefixScore(int[] nums) {
        long[] res = new long[nums.length];
        long top = 0;
        long score = 0;
        for (int i = 0; i < nums.length; i++) {
            top = Math.max(top, nums[i]); // the largest number so far
            score += nums[i] + top; // this number's conversion
            res[i] = score;
        }
        return res;
    }
}
