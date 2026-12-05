class Solution {
    public int dominantIndices(int[] nums) {
        int n = nums.length;
        long sum = 0; // sum of the numbers after i
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (i < n - 1 && (long) nums[i] * (n - 1 - i) > sum) { // bigger than the average after it
                count++;
            }
            sum += nums[i];
        }
        return count;
    }
}
