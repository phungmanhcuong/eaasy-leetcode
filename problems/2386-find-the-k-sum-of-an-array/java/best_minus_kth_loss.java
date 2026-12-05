class Solution {
    public long kSum(int[] nums, int k) {
        long best = 0;
        int n = nums.length;
        long[] cost = new long[n]; // what it costs to change the best choice at this number
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                best += nums[i];
            }
            cost[i] = Math.abs((long) nums[i]);
        }
        Arrays.sort(cost);
        // k-th smallest subset sum of `cost` (the empty set, 0, is the first)
        PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        heap.add(new long[] {cost[0], 0}); // {subset sum, index of its largest chosen cost}
        long loss = 0;
        for (int step = 1; step < k; step++) {
            long[] cur = heap.poll();
            loss = cur[0];
            int i = (int) cur[1];
            if (i + 1 < n) {
                heap.add(new long[] {cur[0] + cost[i + 1], i + 1}); // also take the next cost
                heap.add(new long[] {cur[0] - cost[i] + cost[i + 1], i + 1}); // swap the last cost for the next
            }
        }
        return best - loss;
    }
}
