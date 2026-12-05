class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int prefix = 0;
        int high = 0; // the empty prefix counts as 0
        int low = 0;
        for (int x : nums) {
            prefix += x;
            high = Math.max(high, prefix);
            low = Math.min(low, prefix);
        }
        return high - low; // the biggest gap between two prefix sums
    }
}
