class Solution {
    public int minCost(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n == 1 ? nums[0] : Math.max(nums[0], nums[1]);
        }
        // best[i][j]: least cost when the array is nums[j] followed by nums[i..]
        int[][] best = new int[n + 2][n];
        for (int i = n; i >= 1; i--) {
            for (int j = 0; j < i; j++) {
                if (i == n) {
                    best[i][j] = nums[j]; // only the kept number is left
                } else if (i == n - 1) {
                    best[i][j] = Math.max(nums[j], nums[i]); // two left: remove both
                } else {
                    int a = nums[j];
                    int b = nums[i];
                    int c = nums[i + 1];
                    int keepC = Math.max(a, b) + best[i + 2][i + 1];
                    int keepB = Math.max(a, c) + best[i + 2][i];
                    int keepA = Math.max(b, c) + best[i + 2][j];
                    best[i][j] = Math.min(keepA, Math.min(keepB, keepC));
                }
            }
        }
        return best[1][0];
    }
}
