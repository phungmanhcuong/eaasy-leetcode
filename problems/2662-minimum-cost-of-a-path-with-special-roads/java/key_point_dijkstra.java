class Solution {
    public int minimumCost(int[] start, int[] target, int[][] specialRoads) {
        int r = specialRoads.length;
        long[] dist = new long[r]; // cheapest way to stand at the end of road i
        Arrays.fill(dist, Long.MAX_VALUE);
        boolean[] done = new boolean[r];
        long best = walk(start[0], start[1], target[0], target[1]); // straight walk
        for (int i = 0; i < r; i++) { // walk to the road's start, then take it
            int[] road = specialRoads[i];
            dist[i] = walk(start[0], start[1], road[0], road[1]) + road[4];
        }
        for (int step = 0; step < r; step++) { // Dijkstra on the road ends (dense: pick the closest each time)
            int u = -1;
            for (int i = 0; i < r; i++) {
                if (!done[i] && (u == -1 || dist[i] < dist[u])) {
                    u = i;
                }
            }
            done[u] = true;
            int x = specialRoads[u][2];
            int y = specialRoads[u][3];
            best = Math.min(best, dist[u] + walk(x, y, target[0], target[1]));
            for (int i = 0; i < r; i++) {
                int[] road = specialRoads[i];
                long via = dist[u] + walk(x, y, road[0], road[1]) + road[4];
                if (via < dist[i]) {
                    dist[i] = via;
                }
            }
        }
        return (int) best;
    }

    private long walk(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2); // ordinary moves cost the Manhattan distance
    }
}
