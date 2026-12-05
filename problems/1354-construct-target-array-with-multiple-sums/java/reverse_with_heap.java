class Solution {
    public boolean isPossible(int[] target) {
        PriorityQueue<Long> heap = new PriorityQueue<>(Collections.reverseOrder());
        long total = 0;
        for (int t : target) {
            heap.add((long) t);
            total += t;
        }
        while (heap.peek() > 1) {
            long largest = heap.poll();
            long rest = total - largest; // the sum of everything else
            if (rest == 1) {
                return true; // [x, 1] can always be undone down to [1, 1]
            }
            if (rest == 0 || largest <= rest) {
                return false; // the largest could not have been made from the rest
            }
            long previous = largest % rest; // undo several steps at once
            if (previous == 0) {
                return false;
            }
            heap.add(previous);
            total = rest + previous;
        }
        return true;
    }
}
