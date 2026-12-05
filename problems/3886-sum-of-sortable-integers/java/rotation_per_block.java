class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int total = 0;
        for (int k = 1; k <= n; k++) {
            if (n % k == 0 && works(nums, sorted, k)) {
                total += k;
            }
        }
        return total;
    }

    private boolean works(int[] nums, int[] sorted, int k) {
        for (int start = 0; start < nums.length; start += k) {
            int drops = 0;
            int after = 0; // where the block's smallest run begins
            for (int t = 0; t < k; t++) {
                int a = nums[start + t];
                int b = nums[start + (t + 1) % k];
                if (a > b) { // a drop, reading the block in a circle
                    drops++;
                    after = (t + 1) % k;
                }
            }
            if (drops > 1) {
                return false; // not a rotation of a sorted block
            }
            for (int t = 0; t < k; t++) {
                if (nums[start + (after + t) % k] != sorted[start + t]) {
                    return false; // wrong numbers for this block
                }
            }
        }
        return true;
    }
}
