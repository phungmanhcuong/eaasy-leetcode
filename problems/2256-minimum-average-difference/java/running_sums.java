class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        long left = 0;
        long best = Long.MAX_VALUE;
        int bestIndex = 0;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long a = left / (i + 1);
            long b = i == n - 1 ? 0 : (total - left) / (n - i - 1); // an empty right part counts as 0
            if (Math.abs(a - b) < best) {
                best = Math.abs(a - b);
                bestIndex = i; // the smallest index wins ties
            }
        }
        return bestIndex;
    }
}
