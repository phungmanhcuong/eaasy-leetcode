class Solution {
    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        // diff[j]: for the current left end i, the best (own score - opponent's score) on nums[i..j]
        int[] diff = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            diff[i] = nums[i]; // one number left: take it
            for (int j = i + 1; j < n; j++) {
                // take the left end and face diff of [i+1..j] (still in diff[j]),
                // or take the right end and face diff of [i..j-1] (already updated in diff[j-1])
                diff[j] = Math.max(nums[i] - diff[j], nums[j] - diff[j - 1]);
            }
        }
        return diff[n - 1] >= 0;
    }
}
