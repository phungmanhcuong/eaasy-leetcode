class Solution {
    public int maxValue(int[] nums, int k) {
        int n = nums.length;
        boolean[][] left = reachable(nums, k, false); // left[i][v]: k picks from nums[0..i] can OR to v
        boolean[][] right = reachable(nums, k, true); // right[i][v]: k picks from nums[i..] can OR to v
        int best = 0;
        for (int i = k - 1; i + k < n; i++) { // the first part ends at i, the second starts after it
            for (int a = 0; a < 128; a++) {
                if (!left[i][a]) {
                    continue;
                }
                for (int b = 0; b < 128; b++) {
                    if (right[i + 1][b]) {
                        best = Math.max(best, a ^ b);
                    }
                }
            }
        }
        return best;
    }

    private boolean[][] reachable(int[] nums, int k, boolean fromRight) {
        int n = nums.length;
        boolean[][] res = new boolean[n][];
        boolean[][] can = new boolean[k + 1][128]; // can[j][v]: j picks so far can OR to v
        can[0][0] = true;
        for (int t = 0; t < n; t++) {
            int i = fromRight ? n - 1 - t : t;
            int x = nums[i];
            for (int j = Math.min(k, t + 1); j >= 1; j--) { // pick x as one more number
                for (int v = 0; v < 128; v++) {
                    if (can[j - 1][v]) {
                        can[j][v | x] = true;
                    }
                }
            }
            res[i] = can[k].clone();
        }
        return res;
    }
}
