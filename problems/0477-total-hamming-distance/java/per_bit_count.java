class Solution {
    public int totalHammingDistance(int[] nums) {
        int n = nums.length;
        int total = 0;
        for (int bit = 0; bit < 31; bit++) {
            int ones = 0;
            for (int x : nums) {
                ones += x >> bit & 1;
            }
            total += ones * (n - ones); // every (1, 0) pair differs in this position
        }
        return total;
    }
}
