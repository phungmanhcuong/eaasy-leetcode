class Solution {
    public int minStartValue(int[] nums) {
        int sum = 0;
        int lowest = 0; // the lowest running total (0 before any step)
        for (int x : nums) {
            sum += x;
            lowest = Math.min(lowest, sum);
        }
        return 1 - lowest; // start + lowest must still be at least 1
    }
}
