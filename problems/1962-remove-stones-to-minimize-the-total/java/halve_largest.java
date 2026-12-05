class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder()); // largest on top
        int total = 0;
        for (int p : piles) {
            heap.add(p);
            total += p;
        }
        for (int i = 0; i < k; i++) {
            int top = heap.poll();
            total -= top / 2; // the biggest pile loses the most
            heap.add(top - top / 2);
        }
        return total;
    }
}
