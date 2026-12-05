class Solution {
    public int maxFrequency(int[] nums, int k) {
        int base = 0;
        for (int x : nums) {
            if (x == k) {
                base++;
            }
        }
        int bestGain = 0;
        for (int v = 1; v <= 50; v++) {
            if (v == k) {
                continue;
            }
            int cur = 0; // Kadane: best subarray of +1 (v) and -1 (k) ending here
            for (int x : nums) {
                if (x == v) {
                    cur++;
                } else if (x == k) {
                    cur--;
                }
                cur = Math.max(cur, 0);
                bestGain = Math.max(bestGain, cur);
            }
        }
        return base + bestGain;
    }
}
