class Solution {
    public int[] maxValue(int[] nums) {
        int n = nums.length;
        int[] preMax = new int[n];
        int[] sufMin = new int[n];
        for (int i = 0; i < n; i++) {
            preMax[i] = i == 0 ? nums[0] : Math.max(preMax[i - 1], nums[i]);
        }
        for (int i = n - 1; i >= 0; i--) {
            sufMin[i] = i == n - 1 ? nums[i] : Math.min(sufMin[i + 1], nums[i]);
        }
        int[] ans = new int[n];
        ans[n - 1] = preMax[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            // a bigger value before i can jump to a smaller value after i: the two sides join
            ans[i] = preMax[i] > sufMin[i + 1] ? ans[i + 1] : preMax[i];
        }
        return ans;
    }
}
