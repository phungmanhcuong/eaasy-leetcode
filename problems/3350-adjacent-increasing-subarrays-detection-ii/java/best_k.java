class Solution {
    public int maxIncreasingSubarrays(List<Integer> nums) {
        int prev = 0;
        int cur = 1;
        int best = 0;
        for (int i = 1; i <= nums.size(); i++) {
            if (i < nums.size() && nums.get(i) > nums.get(i - 1)) {
                cur++;
            } else {
                best = Math.max(best, Math.max(cur / 2, Math.min(prev, cur))); // inside one run, or across two
                prev = cur;
                cur = 1;
            }
        }
        return best;
    }
}
