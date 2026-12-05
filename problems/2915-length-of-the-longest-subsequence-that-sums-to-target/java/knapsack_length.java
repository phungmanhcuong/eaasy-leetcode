class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[] most = new int[target + 1]; // most numbers adding up to exactly s; -1 = impossible
        Arrays.fill(most, -1);
        most[0] = 0;
        for (int x : nums) {
            for (int s = target; s >= x; s--) { // high to low: x is used at most once
                if (most[s - x] >= 0) {
                    most[s] = Math.max(most[s], most[s - x] + 1);
                }
            }
        }
        return most[target];
    }
}
