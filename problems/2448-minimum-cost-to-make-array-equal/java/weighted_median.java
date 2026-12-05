class Solution {
    public long minCost(int[] nums, int[] cost) {
        int n = nums.length;
        Integer[] idx = new Integer[n];
        long totalWeight = 0;
        for (int i = 0; i < n; i++) {
            idx[i] = i;
            totalWeight += cost[i];
        }
        Arrays.sort(idx, (a, b) -> nums[a] - nums[b]);
        long passed = 0;
        int target = 0;
        for (int i : idx) {
            passed += cost[i];
            if (2 * passed >= totalWeight) { // the weighted median
                target = nums[i];
                break;
            }
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (long) Math.abs(nums[i] - target) * cost[i];
        }
        return total;
    }
}
