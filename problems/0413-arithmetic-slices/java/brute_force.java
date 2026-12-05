class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;
        int total = 0;
        for (int start = 0; start + 2 < n; start++) {
            int diff = nums[start + 1] - nums[start];
            for (int end = start + 2; end < n && nums[end] - nums[end - 1] == diff; end++) {
                total++; // nums[start..end] is arithmetic
            }
        }
        return total;
    }
}
