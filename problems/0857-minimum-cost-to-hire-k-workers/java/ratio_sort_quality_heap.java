class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        // by wage / quality ascending; compare a/b < c/d as a*d < c*b
        Arrays.sort(order, (a, b) -> Long.compare((long) wage[a] * quality[b], (long) wage[b] * quality[a]));
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder()); // qualities kept, largest on top
        long sum = 0; // total quality of the kept workers
        double best = Double.MAX_VALUE;
        for (int i : order) {
            heap.add(quality[i]);
            sum += quality[i];
            if (heap.size() > k) {
                sum -= heap.poll(); // drop the most expensive quality
            }
            if (heap.size() == k) {
                // worker i has the highest ratio in the group: everyone is paid at that rate
                best = Math.min(best, sum * (double) wage[i] / quality[i]);
            }
        }
        return best;
    }
}
