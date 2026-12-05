class Solution {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        if (k == n) { // one window holds everything
            int best = nums[0];
            for (int x : nums) {
                best = Math.max(best, x);
            }
            return best;
        }
        int best = -1;
        if (k == 1) { // each window is one number
            for (int x : nums) {
                if (count.get(x) == 1) {
                    best = Math.max(best, x);
                }
            }
            return best;
        }
        if (count.get(nums[0]) == 1) { // the first number is in only the first window
            best = Math.max(best, nums[0]);
        }
        if (count.get(nums[n - 1]) == 1) {
            best = Math.max(best, nums[n - 1]);
        }
        return best;
    }
}
