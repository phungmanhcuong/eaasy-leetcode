class Solution {
    public long maxAlternatingSum(int[] nums) {
        final long none = Long.MIN_VALUE / 4;
        // for subarrays ending at the current element: [deletion used][0: element added, 1: element subtracted]
        long[][] prev = {{none, none}, {none, none}};
        long[][] prev2 = {{none, none}, {none, none}}; // the same, one element earlier
        long best = Long.MIN_VALUE;
        for (int x : nums) {
            long[][] cur = new long[2][2];
            cur[0][0] = Math.max(x, prev[0][1] + x); // start here, or follow a subtracted element
            cur[0][1] = prev[0][0] - x;
            cur[1][0] = Math.max(prev[1][1] + x, prev2[0][1] + x); // the deletion was earlier, or delete the element just before
            cur[1][1] = Math.max(prev[1][0] - x, prev2[0][0] - x);
            for (long[] row : cur) {
                for (long v : row) {
                    best = Math.max(best, v);
                }
            }
            prev2 = prev;
            prev = cur;
        }
        return best;
    }
}
