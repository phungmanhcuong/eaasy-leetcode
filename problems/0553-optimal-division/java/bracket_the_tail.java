class Solution {
    public String optimalDivision(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return Integer.toString(nums[0]);
        }
        if (n == 2) {
            return nums[0] + "/" + nums[1]; // parentheses would be redundant
        }
        StringBuilder sb = new StringBuilder();
        sb.append(nums[0]).append("/(").append(nums[1]);
        for (int i = 2; i < n; i++) {
            sb.append('/').append(nums[i]);
        }
        return sb.append(')').toString();
    }
}
