class Solution {
    public int[] minCost(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] closest = new int[n];
        for (int x = 0; x < n; x++) {
            if (x == 0) {
                closest[x] = 1;
            } else if (x == n - 1) {
                closest[x] = n - 2;
            } else {
                long left = (long) nums[x] - nums[x - 1];
                long right = (long) nums[x + 1] - nums[x];
                closest[x] = right < left ? x + 1 : x - 1; // a tie goes to the smaller index
            }
        }
        long[] rightCost = new long[n]; // rightCost[x] = cost of the steps 0 -> 1 -> ... -> x
        long[] leftCost = new long[n]; // leftCost[x] = cost of the steps x -> x - 1 -> ... -> 0
        for (int x = 1; x < n; x++) {
            long gap = (long) nums[x] - nums[x - 1];
            rightCost[x] = rightCost[x - 1] + (closest[x - 1] == x ? 1 : gap); // step x - 1 -> x
            leftCost[x] = leftCost[x - 1] + (closest[x] == x - 1 ? 1 : gap); // step x -> x - 1
        }
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0];
            int r = queries[i][1];
            ans[i] = (int) (l <= r ? rightCost[r] - rightCost[l] : leftCost[l] - leftCost[r]);
        }
        return ans;
    }
}
