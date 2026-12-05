class Solution {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int x : nums) {
            heap.add(x);
        }
        for (int i = 0; i < k; i++) {
            heap.add(heap.poll() + 1); // +1 on the smallest number grows the product the most
        }
        final long mod = 1_000_000_007;
        long product = 1;
        for (int x : heap) {
            product = product * x % mod;
        }
        return (int) product;
    }
}
