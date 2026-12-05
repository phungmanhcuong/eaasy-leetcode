class Solution {
    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;
        int[] up = new int[n]; // longest strictly increasing subsequence ending at i
        int[] down = new int[n]; // longest strictly decreasing subsequence starting at i
        for (int i = 0; i < n; i++) {
            up[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    up[i] = Math.max(up[i], up[j] + 1);
                }
            }
        }
        for (int i = n - 1; i >= 0; i--) {
            down[i] = 1;
            for (int j = n - 1; j > i; j--) {
                if (nums[j] < nums[i]) {
                    down[i] = Math.max(down[i], down[j] + 1);
                }
            }
        }
        int keep = 0;
        for (int i = 1; i < n - 1; i++) {
            if (up[i] > 1 && down[i] > 1) { // a real peak: something on both sides
                keep = Math.max(keep, up[i] + down[i] - 1);
            }
        }
        return n - keep;
    }
}
