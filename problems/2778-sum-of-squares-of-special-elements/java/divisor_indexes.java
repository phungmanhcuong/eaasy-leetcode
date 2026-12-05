class Solution {
    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int total = 0;
        for (int i = 1; i <= n; i++) { // 1-based index
            if (n % i == 0) {
                total += nums[i - 1] * nums[i - 1];
            }
        }
        return total;
    }
}
