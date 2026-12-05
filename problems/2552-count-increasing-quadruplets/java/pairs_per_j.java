class Solution {
    public long countQuadruplets(int[] nums) {
        int n = nums.length;
        long[] pairs = new long[n]; // pairs[j]: (i, k) so far with i < j < k and nums[i] < nums[k] < nums[j]
        long total = 0;
        for (int k = 0; k < n; k++) { // the newest index, playing either "k" or "l"
            long less = 0; // earlier indexes (before j) with a value below nums[k]
            for (int j = 0; j < k; j++) {
                if (nums[j] < nums[k]) {
                    less++;
                    total += pairs[j]; // nums[k] > nums[j]: k is the l for all of j's pairs
                } else {
                    pairs[j] += less; // nums[k] < nums[j]: k is a new k for j, with each smaller i before j
                }
            }
        }
        return total;
    }
}
