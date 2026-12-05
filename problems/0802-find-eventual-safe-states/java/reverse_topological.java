class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> reversed = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            reversed.add(new ArrayList<>());
        }
        int[] outDegree = new int[n]; // out-edges not yet known to lead to a safe node
        Deque<Integer> queue = new ArrayDeque<>();
        for (int u = 0; u < n; u++) {
            outDegree[u] = graph[u].length;
            for (int v : graph[u]) {
                reversed.get(v).add(u);
            }
            if (outDegree[u] == 0) {
                queue.add(u); // terminal nodes are safe
            }
        }
        boolean[] safe = new boolean[n];
        while (!queue.isEmpty()) {
            int v = queue.poll();
            safe[v] = true;
            for (int u : reversed.get(v)) {
                if (--outDegree[u] == 0) {
                    queue.add(u); // every edge out of u leads to a safe node
                }
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (safe[i]) {
                res.add(i);
            }
        }
        return res;
    }
}
