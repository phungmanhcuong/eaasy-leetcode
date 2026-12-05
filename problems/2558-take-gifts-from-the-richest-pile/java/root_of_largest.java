class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int g : gifts) {
            heap.add(g);
        }
        for (int i = 0; i < k; i++) {
            heap.add((int) Math.sqrt(heap.poll())); // the richest pile keeps only its square root
        }
        long left = 0;
        for (int g : heap) {
            left += g;
        }
        return left;
    }
}
