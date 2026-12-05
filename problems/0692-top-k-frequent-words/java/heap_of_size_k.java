class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> count = new HashMap<>();
        for (String w : words) {
            count.merge(w, 1, Integer::sum);
        }
        // the top of the heap is the WORST kept word: lowest count, and among equals the alphabetically last
        PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
            int byCount = Integer.compare(count.get(a), count.get(b));
            return byCount != 0 ? byCount : b.compareTo(a);
        });
        for (String w : count.keySet()) {
            heap.add(w);
            if (heap.size() > k) {
                heap.poll(); // evict the worst
            }
        }
        LinkedList<String> res = new LinkedList<>();
        while (!heap.isEmpty()) {
            res.addFirst(heap.poll()); // the heap yields worst first: build the answer back to front
        }
        return res;
    }
}
