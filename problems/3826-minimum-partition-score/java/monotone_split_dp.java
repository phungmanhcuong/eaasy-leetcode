class Solution {
    private long[] pre;

    public long minPartitionScore(int[] nums, int k) {
        int n = nums.length;
        pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
        long[] prev = new long[n + 1]; // best score of the first i numbers with g - 1 pieces
        int[] prevCut = new int[n + 1]; // where its last piece started
        for (int i = 1; i <= n; i++) {
            prev[i] = cost(0, i); // one piece
        }
        for (int g = 2; g <= k; g++) {
            long[] cur = new long[n + 1];
            int[] curCut = new int[n + 1];
            for (int i = n; i >= g; i--) { // right to left, so curCut[i + 1] is known
                int lo = Math.max(prevCut[i], g - 1);
                int hi = i < n ? Math.min(curCut[i + 1], i - 1) : i - 1;
                cur[i] = Long.MAX_VALUE;
                for (int j = lo; j <= hi; j++) { // the last piece is nums[j .. i - 1]
                    long v = prev[j] + cost(j, i);
                    if (v < cur[i]) {
                        cur[i] = v;
                        curCut[i] = j;
                    }
                }
            }
            prev = cur;
            prevCut = curCut;
        }
        return prev[n];
    }

    private long cost(int j, int i) { // value of the piece nums[j .. i - 1]
        long s = pre[i] - pre[j];
        return s * (s + 1) / 2;
    }
}
