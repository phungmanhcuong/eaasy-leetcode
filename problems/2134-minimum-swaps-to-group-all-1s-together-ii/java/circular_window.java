class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int ones = 0;
        for (int x : nums) {
            ones += x;
        }
        int zerosIn = 0; // zeros inside the current window of length `ones`
        for (int i = 0; i < ones; i++) {
            zerosIn += 1 - nums[i];
        }
        int best = zerosIn;
        for (int start = 1; start < n; start++) { // the window wraps around the end
            zerosIn += (1 - nums[(start + ones - 1) % n]) - (1 - nums[start - 1]);
            best = Math.min(best, zerosIn);
        }
        return best; // each zero in the block swaps with a one outside it
    }
}
