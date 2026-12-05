class Solution {
    public int findMaximumLength(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
        int[] pieces = new int[n + 1]; // most pieces for the first i numbers
        long[] last = new long[n + 1]; // the smallest possible last piece for that
        int[] queue = new int[n + 1]; // candidate split points j, with pre[j] + last[j] rising
        int head = 0;
        int tail = 0;
        queue[tail++] = 0;
        for (int i = 1; i <= n; i++) {
            // move to the largest j whose next piece (pre[i] - pre[j]) is big enough
            while (head + 1 < tail && pre[queue[head + 1]] + last[queue[head + 1]] <= pre[i]) {
                head++;
            }
            int j = queue[head];
            pieces[i] = pieces[j] + 1;
            last[i] = pre[i] - pre[j];
            long key = pre[i] + last[i];
            while (tail > head && pre[queue[tail - 1]] + last[queue[tail - 1]] >= key) {
                tail--; // a later split point that is at least as easy to use replaces it
            }
            queue[tail++] = i;
        }
        return pieces[n];
    }
}
