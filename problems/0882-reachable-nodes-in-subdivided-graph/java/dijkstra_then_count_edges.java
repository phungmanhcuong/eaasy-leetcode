class Solution {
    public int reachableNodes(int[][] edges, int maxMoves, int n) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2] + 1}); // crossing an edge with c new nodes costs c + 1 moves
            adj.get(e[1]).add(new int[] {e[0], e[2] + 1});
        }
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        heap.add(new int[] {0, 0});
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            if (cur[0] > dist[cur[1]]) {
                continue;
            }
            for (int[] e : adj.get(cur[1])) {
                int nd = cur[0] + e[1];
                if (nd <= maxMoves && nd < dist[e[0]]) {
                    dist[e[0]] = nd;
                    heap.add(new int[] {nd, e[0]});
                }
            }
        }
        int reachable = 0;
        for (int d : dist) {
            if (d <= maxMoves) {
                reachable++; // an original node
            }
        }
        for (int[] e : edges) {
            int fromU = dist[e[0]] <= maxMoves ? maxMoves - dist[e[0]] : 0; // moves left on arriving at u
            int fromV = dist[e[1]] <= maxMoves ? maxMoves - dist[e[1]] : 0;
            reachable += Math.min(e[2], fromU + fromV); // new nodes covered from both ends, never more than exist
        }
        return reachable;
    }
}
