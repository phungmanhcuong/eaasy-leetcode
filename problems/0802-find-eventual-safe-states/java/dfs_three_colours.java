class Solution {
    private int[][] graph;
    private int[] state; // 0 = unvisited, 1 = on the current path (or known unsafe), 2 = safe

    public List<Integer> eventualSafeNodes(int[][] graph) {
        this.graph = graph;
        state = new int[graph.length];
        List<Integer> res = new ArrayList<>();
        for (int u = 0; u < graph.length; u++) {
            if (isSafe(u)) {
                res.add(u);
            }
        }
        return res;
    }

    private boolean isSafe(int u) {
        if (state[u] != 0) {
            return state[u] == 2; // state 1 here means: on the path (a cycle) or already found unsafe
        }
        state[u] = 1;
        for (int v : graph[u]) {
            if (!isSafe(v)) {
                return false; // u stays in state 1: unsafe
            }
        }
        state[u] = 2;
        return true;
    }
}
