class Solution {
    public int maxOperations(int[] nums) {
        int n = nums.length;
        int[] scores = {nums[0] + nums[1], nums[n - 2] + nums[n - 1], nums[0] + nums[n - 1]}; // first move options
        int best = 0;
        for (int score : scores) {
            int[][] most = new int[n + 1][n + 1]; // most[l][r]: operations on nums[l..r-1]
            for (int len = 2; len <= n; len++) {
                for (int l = 0; l + len <= n; l++) {
                    int r = l + len; // nums[l..r-1]
                    int v = 0;
                    if (nums[l] + nums[l + 1] == score) {
                        v = Math.max(v, 1 + most[l + 2][r]); // the first two
                    }
                    if (nums[r - 2] + nums[r - 1] == score) {
                        v = Math.max(v, 1 + most[l][r - 2]); // the last two
                    }
                    if (nums[l] + nums[r - 1] == score) {
                        v = Math.max(v, 1 + most[l + 1][r - 1]); // the first and the last
                    }
                    most[l][r] = v;
                }
            }
            best = Math.max(best, most[0][n]);
        }
        return best;
    }
}
