class KthLargest {
    private final PriorityQueue<Integer> heap = new PriorityQueue<>(); // the k largest values; smallest on top
    private final int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int x : nums) {
            add(x);
        }
    }

    public int add(int val) {
        heap.add(val);
        if (heap.size() > k) {
            heap.poll(); // a value below the k largest can never become the answer again
        }
        return heap.peek();
    }
}
