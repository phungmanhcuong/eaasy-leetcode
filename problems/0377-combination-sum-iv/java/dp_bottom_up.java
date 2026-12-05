class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] ways = new int[target + 1]; // ways[t]: number of ordered sequences that sum to t
        ways[0] = 1; // the empty sequence
        for (int t = 1; t <= target; t++) {
            for (int x : nums) {
                if (x <= t) {
                    ways[t] += ways[t - x]; // sequences for t whose LAST number is x
                }
            }
        }
        return ways[target];
    }
}
