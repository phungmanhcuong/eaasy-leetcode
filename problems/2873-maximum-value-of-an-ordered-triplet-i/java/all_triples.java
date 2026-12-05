class Solution {
    public long maximumTripletValue(int[] nums) {
        int n = nums.length;
        long best = 0; // all values negative: the answer is 0
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    best = Math.max(best, (long) (nums[i] - nums[j]) * nums[k]);
                }
            }
        }
        return best;
    }
}
