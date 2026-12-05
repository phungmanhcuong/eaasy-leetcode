class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        PriorityQueue<int[]> heap = new PriorityQueue<>( // {cost, index}: cheapest, then smallest index
            (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
        int left = 0;
        int right = costs.length - 1;
        for (int i = 0; i < candidates && left <= right; i++) {
            heap.add(new int[] {costs[left], left++});
        }
        for (int i = 0; i < candidates && left <= right; i++) {
            heap.add(new int[] {costs[right], right--});
        }
        long total = 0;
        for (int round = 0; round < k; round++) {
            int[] hired = heap.poll();
            total += hired[0];
            if (left <= right) { // refill from the side the hired worker came from
                if (hired[1] < left) {
                    heap.add(new int[] {costs[left], left++});
                } else {
                    heap.add(new int[] {costs[right], right--});
                }
            }
        }
        return total;
    }
}
