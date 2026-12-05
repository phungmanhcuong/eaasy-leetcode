class Solution {
    public long maximumSum(int[] nums, int m, int l, int r) {
        int n = nums.length;
        final long none = Long.MIN_VALUE / 4;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
        long[] prev = new long[n + 1]; // exactly j - 1 subarrays inside the first i numbers (j - 1 = 0: zero)
        long answer = none;
        for (int j = 1; j <= m; j++) {
            long[] cur = new long[n + 1];
            Arrays.fill(cur, none);
            Deque<Integer> window = new ArrayDeque<>(); // starts t, best prev[t] - pre[t] at the front
            for (int i = 1; i <= n; i++) {
                int t = i - l; // a new start becomes allowed
                if (t >= 0 && prev[t] > none) {
                    while (!window.isEmpty() && prev[window.peekLast()] - pre[window.peekLast()] <= prev[t] - pre[t]) {
                        window.pollLast();
                    }
                    window.addLast(t);
                }
                while (!window.isEmpty() && window.peekFirst() < i - r) {
                    window.pollFirst(); // too long
                }
                cur[i] = cur[i - 1]; // the i-th number is not in the last subarray
                if (!window.isEmpty()) {
                    int s = window.peekFirst();
                    cur[i] = Math.max(cur[i], prev[s] - pre[s] + pre[i]);
                }
            }
            answer = Math.max(answer, cur[n]);
            prev = cur;
        }
        return answer;
    }
}
