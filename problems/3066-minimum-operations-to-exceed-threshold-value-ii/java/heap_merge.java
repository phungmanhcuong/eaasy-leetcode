class Solution {
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        for (int x : nums) {
            heap.add((long) x);
        }
        int ops = 0;
        while (heap.peek() < k) {
            long x = heap.poll(); // the smallest
            long y = heap.poll(); // the next smallest
            heap.add(2 * x + y); // can exceed 32 bits
            ops++;
        }
        return ops;
    }
}
