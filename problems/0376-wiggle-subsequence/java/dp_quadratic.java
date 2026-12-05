class Solution {
    public int wiggleMaxLength(int[] nums) {
        int n = nums.length;
        int[] up = new int[n]; // up[i]: longest wiggle subsequence ending at i with a rise into i
        int[] down = new int[n];
        int best = 1;
        for (int i = 0; i < n; i++) {
            up[i] = 1;
            down[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    up[i] = Math.max(up[i], down[j] + 1);
                } else if (nums[i] < nums[j]) {
                    down[i] = Math.max(down[i], up[j] + 1);
                }
            }
            best = Math.max(best, Math.max(up[i], down[i]));
        }
        return best;
    }
}
