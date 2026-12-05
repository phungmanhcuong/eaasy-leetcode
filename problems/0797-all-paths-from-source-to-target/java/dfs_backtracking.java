class Solution {
    private final List<List<Integer>> res = new ArrayList<>();
    private final List<Integer> path = new ArrayList<>();
    private int[][] graph;

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        this.graph = graph;
        path.add(0);
        walk(0);
        return res;
    }

    private void walk(int node) {
        if (node == graph.length - 1) {
            res.add(new ArrayList<>(path)); // copy: the shared path keeps changing
            return;
        }
        for (int next : graph[node]) {
            path.add(next);
            walk(next);
            path.remove(path.size() - 1); // undo before trying the next edge
        }
    }
}
