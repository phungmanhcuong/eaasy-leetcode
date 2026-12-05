class Solution {
    public int maximumScore(int[] nums, int[] multipliers) {
        int n = nums.length;
        int m = multipliers.length;
        int[] best = new int[m + 1]; // best[left] after all m operations: nothing more to add
        for (int i = m - 1; i >= 0; i--) { // i operations already done
            int[] cur = new int[i + 1];
            for (int left = 0; left <= i; left++) { // `left` numbers already taken from the front
                int right = n - 1 - (i - left); // the next number at the back
                int takeFront = multipliers[i] * nums[left] + best[left + 1];
                int takeBack = multipliers[i] * nums[right] + best[left];
                cur[left] = Math.max(takeFront, takeBack);
            }
            best = cur;
        }
        return best[0];
    }
}
