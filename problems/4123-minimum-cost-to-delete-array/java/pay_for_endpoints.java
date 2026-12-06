class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;
        long cost = (long) nums[0] + nums[n - 1]; // these two are always the ends of some block
        int[] middle = Arrays.copyOfRange(nums, 1, n - 1);
        Arrays.sort(middle);
        for (int t = 0; t + 1 < middle.length; t += 2) {
            long pair = (long) middle[t] + middle[t + 1];
            if (pair >= 0) {
                break; // more ends would only cost more
            }
            cost += pair; // one more block whose two ends are this pair
        }
        return cost;
    }
}
