class Solution {
    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        List<List<Integer>>[] next = new List[2]; // next[colour].get(u): targets of u's edges of that colour
        for (int colour = 0; colour < 2; colour++) {
            next[colour] = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                next[colour].add(new ArrayList<>());
            }
        }
        for (int[] e : redEdges) {
            next[0].get(e[0]).add(e[1]);
        }
        for (int[] e : blueEdges) {
            next[1].get(e[0]).add(e[1]);
        }
        int[][] dist = new int[n][2]; // dist[u][c]: shortest alternating path to u whose last edge has colour c
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        Deque<int[]> queue = new ArrayDeque<>();
        dist[0][0] = 0;
        dist[0][1] = 0; // at the start either colour may come first
        queue.add(new int[] {0, 0});
        queue.add(new int[] {0, 1});
        while (!queue.isEmpty()) {
            int[] state = queue.poll();
            int u = state[0];
            int colour = 1 - state[1]; // the next edge must have the other colour
            for (int v : next[colour].get(u)) {
                if (dist[v][colour] < 0) {
                    dist[v][colour] = dist[u][state[1]] + 1;
                    queue.add(new int[] {v, colour});
                }
            }
        }
        int[] res = new int[n];
        for (int u = 0; u < n; u++) {
            int a = dist[u][0];
            int b = dist[u][1];
            res[u] = a < 0 ? b : b < 0 ? a : Math.min(a, b);
        }
        return res;
    }
}
