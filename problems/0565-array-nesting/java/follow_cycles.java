class Solution {
    public int arrayNesting(int[] nums) {
        boolean[] seen = new boolean[nums.length];
        int best = 0;
        for (int start = 0; start < nums.length; start++) {
            int length = 0;
            for (int i = start; !seen[i]; i = nums[i]) { // walk the cycle that contains `start`
                seen[i] = true;
                length++;
            }
            best = Math.max(best, length); // 0 if the cycle was walked before
        }
        return best;
    }
}
