class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(); // min-heap holding the k largest values so far
        for (int x : nums) {
            heap.add(x);
            if (heap.size() > k) {
                heap.poll(); // drop the smallest: it is not among the k largest
            }
        }
        return heap.peek(); // the smallest of the k largest = the k-th largest
    }
}
