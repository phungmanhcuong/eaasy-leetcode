class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int[] best = new int[n + 1]; // best[i]: largest sum obtainable from the first i elements
        for (int i = 1; i <= n; i++) {
            int blockMax = 0;
            for (int len = 1; len <= k && len <= i; len++) { // the last block is arr[i - len .. i - 1]
                blockMax = Math.max(blockMax, arr[i - len]);
                best[i] = Math.max(best[i], best[i - len] + blockMax * len);
            }
        }
        return best[n];
    }
}
