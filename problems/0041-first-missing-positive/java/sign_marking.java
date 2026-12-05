class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        // 1. values outside 1..n cannot matter; replace them by n + 1 so that every cell is positive
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }
        // 2. for each value v in 1..n make the cell at index v - 1 negative: "v is present"
        for (int i = 0; i < n; i++) {
            int v = Math.abs(nums[i]);
            if (v <= n && nums[v - 1] > 0) {
                nums[v - 1] = -nums[v - 1];
            }
        }
        // 3. the first cell that stayed positive names the missing value
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        return n + 1;
    }
}
