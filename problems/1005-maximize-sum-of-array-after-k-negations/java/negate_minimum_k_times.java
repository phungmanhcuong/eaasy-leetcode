class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int x : nums) {
            heap.add(x);
        }
        for (int i = 0; i < k; i++) {
            heap.add(-heap.poll()); // flipping the minimum is always the best single flip
        }
        int sum = 0;
        for (int x : heap) {
            sum += x;
        }
        return sum;
    }
}
