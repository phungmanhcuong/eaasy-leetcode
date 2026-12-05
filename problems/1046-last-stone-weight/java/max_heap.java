class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : stones) {
            heap.add(s);
        }
        while (heap.size() > 1) {
            int heaviest = heap.poll();
            int second = heap.poll();
            if (heaviest != second) {
                heap.add(heaviest - second); // the smaller stone is destroyed, the larger one shrinks
            }
        }
        return heap.isEmpty() ? 0 : heap.peek();
    }
}
