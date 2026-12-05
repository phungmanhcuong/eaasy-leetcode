class Solution {
    private long[] sum;
    private long[] pre;
    private long[] suf;
    private long[] best;
    private int size;

    public long maxSubarraySum(int[] nums) {
        int n = nums.length;
        int top = Integer.MIN_VALUE;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        if (top < 0) {
            return top; // every sum is negative: the best is the largest single number
        }
        size = 1;
        while (size < n) {
            size *= 2;
        }
        sum = new long[2 * size];
        pre = new long[2 * size];
        suf = new long[2 * size];
        best = new long[2 * size];
        for (int i = 0; i < n; i++) {
            set(i, nums[i]);
        }
        long answer = best[1]; // removing nothing
        Map<Integer, List<Integer>> where = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                where.computeIfAbsent(nums[i], z -> new ArrayList<>()).add(i);
            }
        }
        for (Map.Entry<Integer, List<Integer>> e : where.entrySet()) {
            for (int i : e.getValue()) {
                set(i, 0); // removed copies add nothing to a sum
            }
            answer = Math.max(answer, best[1]);
            for (int i : e.getValue()) {
                set(i, e.getKey()); // put them back
            }
        }
        return answer;
    }

    private void set(int i, long v) {
        int p = i + size;
        sum[p] = v;
        pre[p] = suf[p] = best[p] = Math.max(0, v); // empty pieces allowed: the answer here is >= 0
        for (p /= 2; p >= 1; p /= 2) {
            int l = 2 * p;
            int r = l + 1;
            sum[p] = sum[l] + sum[r];
            pre[p] = Math.max(pre[l], sum[l] + pre[r]);
            suf[p] = Math.max(suf[r], sum[r] + suf[l]);
            best[p] = Math.max(Math.max(best[l], best[r]), suf[l] + pre[r]);
        }
    }
}
