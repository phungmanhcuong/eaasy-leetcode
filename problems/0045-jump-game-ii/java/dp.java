class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int[] best = new int[n]; // best[i]: fewest jumps to reach index i
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= Math.min(n - 1, i + nums[i]); j++) {
                best[j] = Math.min(best[j], best[i] + 1);
            }
        }
        return best[n - 1];
    }
}
