class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;
        int best = Integer.MIN_VALUE;
        for (int k = 0; k < n; k++) {
            int f = 0;
            for (int i = 0; i < n; i++) {
                f += i * nums[((i - k) % n + n) % n]; // after k right rotations, position i holds nums[i - k]
            }
            best = Math.max(best, f);
        }
        return best;
    }
}
