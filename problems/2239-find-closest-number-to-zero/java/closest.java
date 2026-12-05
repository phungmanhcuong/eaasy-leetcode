class Solution {
    public int findClosestNumber(int[] nums) {
        int best = nums[0];
        for (int x : nums) {
            if (Math.abs(x) < Math.abs(best) || (Math.abs(x) == Math.abs(best) && x > best)) {
                best = x; // closer to 0, or as close and larger
            }
        }
        return best;
    }
}
