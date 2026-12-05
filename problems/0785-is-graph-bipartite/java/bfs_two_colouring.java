class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] colour = new int[n]; // 0: not coloured yet; 1 and -1: the two sides
        for (int start = 0; start < n; start++) {
            if (colour[start] != 0) {
                continue;
            }
            colour[start] = 1; // every component is coloured separately
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(start);
            while (!queue.isEmpty()) {
                int u = queue.poll();
                for (int v : graph[u]) {
                    if (colour[v] == 0) {
                        colour[v] = -colour[u];
                        queue.add(v);
                    } else if (colour[v] == colour[u]) {
                        return false; // an edge inside one side: an odd cycle
                    }
                }
            }
        }
        return true;
    }
}
