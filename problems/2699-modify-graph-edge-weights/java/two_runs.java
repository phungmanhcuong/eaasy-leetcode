class Solution {
    private static final long BIG = 2_000_000_000L;

    public int[][] modifiedGraphEdges(int n, int[][] edges, int source, int destination, int target) {
        List<List<int[]>> adj = new ArrayList<>(); // {neighbour, edge index}
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(new int[] {edges[i][1], i});
            adj.get(edges[i][1]).add(new int[] {edges[i][0], i});
        }
        long[] first = dijkstra(n, adj, edges, source, null, 0, 0); // unknown edges count as 1
        if (first[destination] > target) {
            return new int[0][]; // even the shortest choice is too long
        }
        long delta = target - first[destination];
        long[] second = dijkstra(n, adj, edges, source, first, delta, 1); // fixes unknown edges on the way
        if (second[destination] != target) {
            return new int[0][]; // known edges alone already give a shorter path
        }
        int[][] res = new int[edges.length][];
        for (int i = 0; i < edges.length; i++) {
            int w = edges[i][2] == -1 ? (int) BIG : edges[i][2]; // never used: make it harmless
            res[i] = new int[] {edges[i][0], edges[i][1], w};
        }
        return res;
    }

    private long[] dijkstra(int n, List<List<int[]>> adj, int[][] edges, int source, long[] first,
                            long delta, int round) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE / 4);
        dist[source] = 0;
        boolean[] done = new boolean[n];
        for (int step = 0; step < n; step++) { // dense Dijkstra: n is small
            int x = -1;
            for (int v = 0; v < n; v++) {
                if (!done[v] && (x == -1 || dist[v] < dist[x])) {
                    x = v;
                }
            }
            done[x] = true;
            for (int[] e : adj.get(x)) {
                int y = e[0];
                long w = edges[e[1]][2];
                if (w == -1) {
                    if (round == 0) {
                        w = 1;
                    } else {
                        // just long enough that going source -> x -> y -> destination costs exactly target
                        w = Math.max(1, Math.min(BIG, delta + first[y] - dist[x]));
                        edges[e[1]][2] = (int) w; // fixed from now on
                    }
                }
                dist[y] = Math.min(dist[y], dist[x] + w);
            }
        }
        return dist;
    }
}
