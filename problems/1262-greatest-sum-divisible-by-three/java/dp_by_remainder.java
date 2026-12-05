class Solution {
    public int maxSumDivThree(int[] nums) {
        int[] best = {0, Integer.MIN_VALUE, Integer.MIN_VALUE}; // best sum with remainder 0, 1, 2 (MIN = impossible)
        for (int x : nums) {
            int[] next = best.clone(); // not taking x keeps the old values
            for (int r = 0; r < 3; r++) {
                if (best[r] != Integer.MIN_VALUE) {
                    int s = best[r] + x; // taking x moves the sum to another remainder
                    next[s % 3] = Math.max(next[s % 3], s);
                }
            }
            best = next;
        }
        return best[0];
    }
}
