class Solution {
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        int prev = 0; // length of the previous increasing run
        int cur = 1; // length of the current run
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
        return best >= k;
    }
}
