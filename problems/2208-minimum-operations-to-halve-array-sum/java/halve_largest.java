class Solution {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> heap = new PriorityQueue<>(Collections.reverseOrder());
        double total = 0;
        for (int x : nums) {
            heap.add((double) x);
            total += x;
        }
        double removed = 0;
        int ops = 0;
        while (removed < total / 2) {
            double top = heap.poll(); // the largest number: halving it removes the most
            removed += top / 2;
            heap.add(top / 2);
            ops++;
        }
        return ops;
    }
}
