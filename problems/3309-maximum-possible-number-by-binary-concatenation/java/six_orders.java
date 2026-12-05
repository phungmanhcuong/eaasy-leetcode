class Solution {
    public int maxGoodNumber(int[] nums) {
        int[][] orders = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 0, 1}, {2, 1, 0}};
        int best = 0;
        for (int[] o : orders) {
            String bits = Integer.toBinaryString(nums[o[0]]) + Integer.toBinaryString(nums[o[1]])
                    + Integer.toBinaryString(nums[o[2]]);
            best = Math.max(best, Integer.parseInt(bits, 2));
        }
        return best;
    }
}
