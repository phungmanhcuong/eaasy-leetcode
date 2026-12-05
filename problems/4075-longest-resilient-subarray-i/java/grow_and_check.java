class Solution {
    public int resilientSubarray(int[] nums, int k) {
        int n = nums.length;
        int best = 1; // one element always works
        for (int i = 0; i < n; i++) {
            int r = nums[i] % k;
            long sum = 0;
            for (int j = i; j < n && nums[j] % k == r; j++) { // every element must share the remainder r
                sum += nums[j];
                if (sum % k == r) { // and so must the whole sum
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }
}
