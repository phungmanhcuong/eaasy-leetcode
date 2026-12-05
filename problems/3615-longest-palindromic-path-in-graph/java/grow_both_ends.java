class Solution {
    public int maxLen(int n, int[][] edges, String label) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[][][] seen = new boolean[1 << n][n][n]; // (used nodes, end a, end b) with a <= b
        Deque<int[]> queue = new ArrayDeque<>();
        int best = 1;
        for (int v = 0; v < n; v++) { // odd length: the middle is one node
            seen[1 << v][v][v] = true;
            queue.add(new int[] {1 << v, v, v});
        }
        for (int[] e : edges) { // even length: the middle is an edge
            if (label.charAt(e[0]) == label.charAt(e[1])) {
                int a = Math.min(e[0], e[1]);
                int b = Math.max(e[0], e[1]);
                int mask = 1 << a | 1 << b;
                if (!seen[mask][a][b]) {
                    seen[mask][a][b] = true;
                    queue.add(new int[] {mask, a, b});
                    best = 2;
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int mask = cur[0];
            for (int x : adj.get(cur[1])) {
                if ((mask >> x & 1) == 1) {
                    continue;
                }
                for (int y : adj.get(cur[2])) {
                    if (y == x || (mask >> y & 1) == 1 || label.charAt(x) != label.charAt(y)) {
                        continue; // both new ends must match
                    }
                    int nm = mask | 1 << x | 1 << y;
                    int a = Math.min(x, y);
                    int b = Math.max(x, y);
                    if (!seen[nm][a][b]) {
                        seen[nm][a][b] = true;
                        best = Math.max(best, Integer.bitCount(nm));
                        queue.add(new int[] {nm, a, b});
                    }
                }
            }
        }
        return best;
    }
}
