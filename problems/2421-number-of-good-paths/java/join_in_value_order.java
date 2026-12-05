class Solution {
    private int[] parent;

    public int numberOfGoodPaths(int[] vals, int[][] edges) {
        int n = vals.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        parent = new int[n];
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> vals[a] - vals[b]); // smallest values first
        int paths = n; // every node alone is a good path
        for (int i = 0; i < n; ) {
            int j = i;
            while (j < n && vals[order[j]] == vals[order[i]]) {
                int v = order[j++];
                for (int u : adj.get(v)) {
                    if (vals[u] <= vals[v]) {
                        parent[find(u)] = find(v); // u was already added: join the groups
                    }
                }
            }
            Map<Integer, Integer> perGroup = new HashMap<>(); // nodes of this value in each group
            for (int k = i; k < j; k++) {
                perGroup.merge(find(order[k]), 1, Integer::sum);
            }
            for (int c : perGroup.values()) {
                paths += c * (c - 1) / 2; // any two of them form a good path
            }
            i = j;
        }
        return paths;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
