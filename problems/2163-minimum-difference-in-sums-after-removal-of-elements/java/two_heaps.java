class Solution {
    public long minimumDifference(int[] nums) {
        int n = nums.length / 3;
        long[] leftSmall = new long[3 * n]; // leftSmall[i]: sum of the n smallest in nums[0..i]
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;
        for (int i = 0; i < 2 * n; i++) {
            maxHeap.add(nums[i]);
            sum += nums[i];
            if (maxHeap.size() > n) {
                sum -= maxHeap.poll(); // drop the largest: keep the n smallest
            }
            leftSmall[i] = sum;
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        sum = 0;
        long best = Long.MAX_VALUE;
        for (int i = 3 * n - 1; i >= n; i--) {
            minHeap.add(nums[i]);
            sum += nums[i];
            if (minHeap.size() > n) {
                sum -= minHeap.poll(); // drop the smallest: keep the n largest
            }
            if (minHeap.size() == n) { // the second part is taken from nums[i..]
                best = Math.min(best, leftSmall[i - 1] - sum);
            }
        }
        return best;
    }
}
