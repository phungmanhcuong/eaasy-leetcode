class Solution {
    public long maximumSum(List<Integer> nums) {
        int n = nums.size();
        long best = 0;
        for (int i = 1; i <= n; i++) { // group i: indexes i*1, i*4, i*9, ... (1-based)
            long sum = 0;
            for (int j = 1; (long) i * j * j <= n; j++) {
                sum += nums.get(i * j * j - 1);
            }
            best = Math.max(best, sum);
        }
        return best;
    }
}
