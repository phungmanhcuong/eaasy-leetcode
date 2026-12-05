class Solution {
    public int countOfPairs(int[] nums) {
        final long mod = 1_000_000_007;
        int top = 0;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        long[] ways = new long[top + 1]; // ways[v]: arr1 at the current index is v
        for (int v = 0; v <= nums[0]; v++) {
            ways[v] = 1;
        }
        for (int i = 1; i < nums.length; i++) {
            long[] pre = new long[top + 2]; // prefix sums of ways
            for (int v = 0; v <= top; v++) {
                pre[v + 1] = (pre[v] + ways[v]) % mod;
            }
            int rise = Math.max(0, nums[i] - nums[i - 1]); // arr1 must rise at least this much
            long[] next = new long[top + 1];
            for (int v = 0; v <= nums[i]; v++) {
                int limit = v - rise; // the previous arr1 value can be at most this
                if (limit >= 0) {
                    next[v] = pre[Math.min(limit, top) + 1];
                }
            }
            ways = next;
        }
        long total = 0;
        for (long w : ways) {
            total = (total + w) % mod;
        }
        return (int) total;
    }
}
