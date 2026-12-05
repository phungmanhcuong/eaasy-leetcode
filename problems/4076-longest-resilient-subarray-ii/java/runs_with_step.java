class Solution {
    public int resilientSubarray(int[] nums, int k) {
        int n = nums.length;
        int best = 1;
        int i = 0;
        while (i < n) {
            int r = nums[i] % k;
            int j = i;
            while (j < n && nums[j] % k == r) {
                j++; // the run of equal remainders is nums[i .. j - 1]
            }
            int run = j - i;
            int step = k / gcd(r, k); // L - 1 must be a multiple of this (r = 0 gives step 1)
            best = Math.max(best, 1 + (run - 1) / step * step);
            i = j;
        }
        return best;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
