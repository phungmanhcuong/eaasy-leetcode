class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int lo = 0;
        int hi = n - 1;
        for (int write = n - 1; write >= 0; write--) {
            // the largest absolute value among the remaining elements is at one of the two ends
            if (Math.abs(nums[lo]) > Math.abs(nums[hi])) {
                res[write] = nums[lo] * nums[lo];
                lo++;
            } else {
                res[write] = nums[hi] * nums[hi];
                hi--;
            }
        }
        return res;
    }
}
