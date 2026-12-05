class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[][] iv = intervals.clone();
        Arrays.sort(iv, (a, b) -> a[0] - b[0]);
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> queries[a] - queries[b]);
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {size, right end}, smallest first
        int[] res = new int[queries.length];
        int next = 0;
        for (int qi : order) {
            int q = queries[qi];
            while (next < iv.length && iv[next][0] <= q) { // intervals that have started
                heap.add(new int[] {iv[next][1] - iv[next][0] + 1, iv[next][1]});
                next++;
            }
            while (!heap.isEmpty() && heap.peek()[1] < q) {
                heap.poll(); // ended before q, and later queries are even bigger
            }
            res[qi] = heap.isEmpty() ? -1 : heap.peek()[0];
        }
        return res;
    }
}
