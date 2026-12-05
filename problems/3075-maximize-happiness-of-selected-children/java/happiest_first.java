class Solution {
    public long maximumHappinessSum(int[] happiness, int k) {
        int[] h = happiness.clone();
        Arrays.sort(h);
        long total = 0;
        for (int i = 0; i < k; i++) {
            total += Math.max(0, h[h.length - 1 - i] - i); // the i-th pick has lost i points
        }
        return total;
    }
}
