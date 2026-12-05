class Solution {
    public int minZeroArray(int[] nums, int[][] queries) {
        int n = nums.length;
        boolean[][] reach = new boolean[n][]; // reach[i][s]: some covering queries add up to s
        int left = 0; // indexes that cannot reach their value yet
        for (int i = 0; i < n; i++) {
            reach[i] = new boolean[nums[i] + 1];
            reach[i][0] = true;
            if (nums[i] > 0) {
                left++;
            }
        }
        if (left == 0) {
            return 0;
        }
        for (int k = 0; k < queries.length; k++) {
            int val = queries[k][2];
            for (int i = queries[k][0]; i <= queries[k][1]; i++) {
                if (reach[i][nums[i]]) {
                    continue; // already done
                }
                for (int s = nums[i]; s >= val; s--) { // 0/1 knapsack: each query used once
                    if (reach[i][s - val]) {
                        reach[i][s] = true;
                    }
                }
                if (reach[i][nums[i]]) {
                    left--;
                }
            }
            if (left == 0) {
                return k + 1;
            }
        }
        return -1;
    }
}
