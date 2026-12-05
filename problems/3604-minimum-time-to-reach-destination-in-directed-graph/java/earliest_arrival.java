class Solution {
    public int minTime(int n, int[][] edges) {
        List<List<int[]>> out = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            out.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            out.get(e[0]).add(new int[] {e[1], e[2], e[3]});
        }
        long[] arrive = new long[n];
        Arrays.fill(arrive, Long.MAX_VALUE);
        arrive[0] = 0;
        PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        heap.add(new long[] {0, 0});
        while (!heap.isEmpty()) {
            long[] cur = heap.poll();
            int u = (int) cur[1];
            if (cur[0] > arrive[u]) {
                continue;
            }
            if (u == n - 1) {
                return (int) cur[0];
            }
            for (int[] e : out.get(u)) {
                long leave = Math.max(cur[0], e[1]); // wait until the edge opens
                if (leave <= e[2] && leave + 1 < arrive[e[0]]) { // it must still be open
                    arrive[e[0]] = leave + 1;
                    heap.add(new long[] {leave + 1, e[0]});
                }
            }
        }
        return -1;
    }
}
