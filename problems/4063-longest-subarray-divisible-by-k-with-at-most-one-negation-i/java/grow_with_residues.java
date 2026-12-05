class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n = nums.length;
        int best = 0;
        for (int i = 0; i < n; i++) {
            boolean[] twice = new boolean[k]; // 2x mod k for the elements inside
            long sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums[j];
                twice[(int) (((2L * nums[j]) % k + k) % k)] = true;
                int r = (int) ((sum % k + k) % k);
                if (r == 0 || twice[r]) { // divisible now, or after negating one element
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }
}
