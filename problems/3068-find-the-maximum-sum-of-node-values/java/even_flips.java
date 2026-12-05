class Solution {
    public long maximumValueSum(int[] nums, int k, int[][] edges) {
        long total = 0;
        int flips = 0; // how many nodes gain from being flipped
        long smallestLoss = Long.MAX_VALUE; // cheapest way to fix an odd number of flips
        for (int x : nums) {
            int y = x ^ k;
            total += Math.max(x, y);
            if (y > x) {
                flips++;
            }
            smallestLoss = Math.min(smallestLoss, Math.abs(x - y));
        }
        // flips must come in pairs; with an odd count, one node takes its worse value
        return flips % 2 == 0 ? total : total - smallestLoss;
    }
}
