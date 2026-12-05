class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[n + 2]; // the balloons with a virtual balloon of value 1 at each end
        a[0] = a[n + 1] = 1;
        System.arraycopy(nums, 0, a, 1, n);
        // best[l][r]: most coins from bursting every balloon strictly between l and r (l and r still standing)
        int[][] best = new int[n + 2][n + 2];
        for (int len = 2; len <= n + 1; len++) { // len = r - l
            for (int l = 0; l + len <= n + 1; l++) {
                int r = l + len;
                for (int k = l + 1; k < r; k++) { // k is the LAST balloon burst between l and r
                    int coins = best[l][k] + a[l] * a[k] * a[r] + best[k][r];
                    best[l][r] = Math.max(best[l][r], coins);
                }
            }
        }
        return best[0][n + 1];
    }
}
