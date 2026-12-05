class Solution {
    public int movesToMakeZigzag(int[] nums) {
        return Math.min(cost(nums, 0), cost(nums, 1));
    }

    /** Moves needed so that every index of the given parity is strictly below both neighbours. */
    private int cost(int[] nums, int parity) {
        int moves = 0;
        for (int i = parity; i < nums.length; i += 2) {
            int lowestNeighbour = Integer.MAX_VALUE;
            if (i > 0) {
                lowestNeighbour = Math.min(lowestNeighbour, nums[i - 1]);
            }
            if (i + 1 < nums.length) {
                lowestNeighbour = Math.min(lowestNeighbour, nums[i + 1]);
            }
            if (nums[i] >= lowestNeighbour) {
                moves += nums[i] - lowestNeighbour + 1; // lower it to one below the smaller neighbour
            }
        }
        return moves;
    }
}
