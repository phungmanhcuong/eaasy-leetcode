class Solution {
    public int[] minimumTime(int n, int[][] edges, int[] disappear) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        heap.add(new int[] {0, 0}); // {time, node}
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int t = cur[0];
            int v = cur[1];
            if (dist[v] != -1) {
                continue; // already reached earlier
            }
            dist[v] = t;
            for (int[] e : adj.get(v)) {
                int arrive = t + e[1];
                if (dist[e[0]] == -1 && arrive < disappear[e[0]]) { // it must still be there
                    heap.add(new int[] {arrive, e[0]});
                }
            }
        }
        return dist;
    }
}
