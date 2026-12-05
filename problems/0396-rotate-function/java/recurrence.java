class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int f = 0; // F(0)
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            f += i * nums[i];
        }
        int best = f;
        for (int k = 1; k < n; k++) {
            // rotating right by one: every element gains one index (+sum), except the last, which drops from n-1 to 0
            f += sum - n * nums[n - k];
            best = Math.max(best, f);
        }
        return best;
    }
}
