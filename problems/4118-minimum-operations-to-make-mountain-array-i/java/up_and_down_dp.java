class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        if (n < 3) {
            return -1; // a mountain needs a peak with numbers on both sides
        }
        int top = 0;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        int maxV = top + n; // higher values never help
        final long inf = Long.MAX_VALUE / 4;
        long[][] down = new long[n][maxV + 1]; // nums[i ..] strictly falling, starting with value v
        for (int i = n - 1; i >= 0; i--) {
            long bestBelow = inf; // cheapest down[i + 1][u] with u < v
            for (int v = 1; v <= maxV; v++) {
                long rest = i == n - 1 ? 0 : bestBelow;
                down[i][v] = rest >= inf ? inf : rest + Math.abs(nums[i] - v);
                if (i < n - 1) {
                    bestBelow = Math.min(bestBelow, down[i + 1][v]); // now u = v is allowed for the next v
                }
            }
        }
        long answer = inf;
        long[] up = new long[maxV + 1]; // nums[0 .. i] strictly rising, ending with value v
        long[] next = new long[maxV + 1];
        for (int i = 0; i < n; i++) {
            long bestBelow = inf;
            for (int v = 1; v <= maxV; v++) {
                long rest = i == 0 ? 0 : bestBelow;
                next[v] = rest >= inf ? inf : rest + Math.abs(nums[i] - v);
                if (i > 0) {
                    bestBelow = Math.min(bestBelow, up[v]);
                }
            }
            long[] t = up;
            up = next;
            next = t;
            if (i >= 1 && i <= n - 2) { // i as the peak
                for (int v = 1; v <= maxV; v++) {
                    if (up[v] < inf && down[i][v] < inf) {
                        answer = Math.min(answer, up[v] + down[i][v] - Math.abs(nums[i] - v));
                    }
                }
            }
        }
        return answer >= inf ? -1 : (int) answer;
    }
}
