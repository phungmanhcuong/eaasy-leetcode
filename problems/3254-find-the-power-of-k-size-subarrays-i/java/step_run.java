class Solution {
    public int[] resultsArray(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        int run = 0; // numbers in the +1 run ending at i
        for (int i = 0; i < n; i++) {
            run = i > 0 && nums[i] == nums[i - 1] + 1 ? run + 1 : 1;
            if (i >= k - 1) {
                res[i - k + 1] = run >= k ? nums[i] : -1; // the window ending at i
            }
        }
        return res;
    }
}
