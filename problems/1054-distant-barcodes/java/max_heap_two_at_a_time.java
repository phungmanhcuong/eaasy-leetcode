class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int b : barcodes) {
            count.merge(b, 1, Integer::sum);
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((p, q) -> q[1] - p[1]); // {value, remaining}, most first
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            heap.add(new int[] {e.getKey(), e.getValue()});
        }
        int[] res = new int[barcodes.length];
        int idx = 0;
        int[] waiting = null; // the code placed last: it may not be used for the next position
        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            res[idx++] = top[0];
            top[1]--;
            if (waiting != null && waiting[1] > 0) {
                heap.add(waiting); // allowed again from the next position on
            }
            waiting = top;
        }
        return res;
    }
}
