class Solution {
    public int rootCount(int[][] edges, int[][] guesses, int k) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        Set<Long> guessed = new HashSet<>(); // (parent, child) pairs someone guessed
        for (int[] g : guesses) {
            guessed.add((long) g[0] * n + g[1]);
        }
        int[] parent = new int[n];
        int[] order = new int[n];
        Arrays.fill(parent, -2);
        parent[0] = -1;
        int cnt = 0;
        order[cnt++] = 0;
        int correct = 0; // correct guesses with root 0
        for (int i = 0; i < cnt; i++) {
            int v = order[i];
            for (int u : adj.get(v)) {
                if (parent[u] == -2) {
                    parent[u] = v;
                    order[cnt++] = u;
                    if (guessed.contains((long) v * n + u)) {
                        correct++;
                    }
                }
            }
        }
        int[] score = new int[n];
        score[0] = correct;
        int roots = 0;
        for (int i = 0; i < n; i++) { // parents before children
            int v = order[i];
            if (v != 0) {
                int p = parent[v];
                score[v] = score[p]
                    - (guessed.contains((long) p * n + v) ? 1 : 0) // p is no longer v's parent
                    + (guessed.contains((long) v * n + p) ? 1 : 0); // v is now p's parent
            }
            if (score[v] >= k) {
                roots++;
            }
        }
        return roots;
    }
}
