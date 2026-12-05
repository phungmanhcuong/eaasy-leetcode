class Solution {
    public long minimumFuelCost(int[][] roads, int seats) {
        int n = roads.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] r : roads) {
            adj.get(r[0]).add(r[1]);
            adj.get(r[1]).add(r[0]);
        }
        int[] parent = new int[n];
        int[] order = new int[n]; // parents before children
        Arrays.fill(parent, -2);
        parent[0] = -1;
        int k = 0;
        order[k++] = 0;
        for (int i = 0; i < k; i++) {
            for (int u : adj.get(order[i])) {
                if (parent[u] == -2) {
                    parent[u] = order[i];
                    order[k++] = u;
                }
            }
        }
        long[] size = new long[n];
        long fuel = 0;
        for (int i = n - 1; i > 0; i--) { // children before parents; skip the capital
            int v = order[i];
            size[v]++; // the representative living here
            fuel += (size[v] + seats - 1) / seats; // cars needed on the road above v
            size[parent[v]] += size[v];
        }
        return fuel;
    }
}
