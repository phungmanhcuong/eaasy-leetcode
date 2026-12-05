class Solution {
    public int minMergedInteger(int[] nums) {
        int best = Integer.MAX_VALUE;
        for (int i = 0; i + 1 < nums.length; i += 2) {
            int merged = Integer.parseInt(nums[i] + "" + nums[i + 1]); // digits of the first, then of the second
            best = Math.min(best, merged);
        }
        return best;
    }
}
