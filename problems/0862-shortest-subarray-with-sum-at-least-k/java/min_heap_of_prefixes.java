class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        // entries {prefix sum, index}; the smallest prefix sum on top
        PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        heap.add(new long[] {0, 0});
        long sum = 0;
        int best = n + 1;
        for (int end = 1; end <= n; end++) {
            sum += nums[end - 1];
            // the smallest earlier prefix gives the largest window sum; every start that reaches k is finished
            while (!heap.isEmpty() && sum - heap.peek()[0] >= k) {
                best = Math.min(best, end - (int) heap.poll()[1]);
            }
            heap.add(new long[] {sum, end});
        }
        return best > n ? -1 : best;
    }
}
