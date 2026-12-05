class Solution {
    public int waysToSplitArray(int[] nums) {
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        long left = 0;
        int ways = 0;
        for (int i = 0; i + 1 < nums.length; i++) { // the right part must not be empty
            left += nums[i];
            if (left >= total - left) {
                ways++;
            }
        }
        return ways;
    }
}
