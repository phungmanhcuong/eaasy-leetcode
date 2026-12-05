class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<double[]>> adj = new ArrayList<>(); // node -> {neighbour, probability}
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(new double[] {edges[i][1], succProb[i]});
            adj.get(edges[i][1]).add(new double[] {edges[i][0], succProb[i]});
        }
        double[] best = new double[n];
        best[start_node] = 1.0;
        PriorityQueue<double[]> heap = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0])); // highest first
        heap.add(new double[] {1.0, start_node});
        while (!heap.isEmpty()) {
            double[] top = heap.poll();
            int v = (int) top[1];
            if (top[0] < best[v]) {
                continue; // an old, worse entry
            }
            if (v == end_node) {
                return top[0]; // final: no later path can be more likely
            }
            for (double[] e : adj.get(v)) {
                int u = (int) e[0];
                double p = top[0] * e[1];
                if (p > best[u]) {
                    best[u] = p;
                    heap.add(new double[] {p, u});
                }
            }
        }
        return 0.0;
    }
}
