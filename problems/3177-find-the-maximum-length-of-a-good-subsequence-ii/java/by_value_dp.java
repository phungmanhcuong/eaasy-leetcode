class Solution {
    public int maximumLength(int[] nums, int k) {
        Map<Integer, int[]> byValue = new HashMap<>(); // value -> longest ending with it, per change count
        int[] best = new int[k + 1]; // longest ending with any value, per change count
        for (int x : nums) {
            int[] mine = byValue.computeIfAbsent(x, v -> new int[k + 1]);
            for (int j = k; j >= 0; j--) { // high j first, so best[j - 1] is still from before x
                int len = mine[j] + 1; // continue a subsequence that already ends with x
                if (j > 0) {
                    len = Math.max(len, best[j - 1] + 1); // follow a different value: one more change
                }
                mine[j] = len;
                best[j] = Math.max(best[j], len);
            }
        }
        return best[k];
    }
}
