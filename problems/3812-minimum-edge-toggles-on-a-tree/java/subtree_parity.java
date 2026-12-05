class Solution {
    public List<Integer> minimumFlips(int n, int[][] edges, String start, String target) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(new int[] {edges[i][1], i});
            adj.get(edges[i][1]).add(new int[] {edges[i][0], i});
        }
        int[] order = new int[n]; // BFS order: parents before children
        int[] parentEdge = new int[n];
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[n];
        int len = 0;
        order[len++] = 0;
        seen[0] = true;
        for (int i = 0; i < len; i++) {
            int v = order[i];
            for (int[] e : adj.get(v)) {
                if (!seen[e[0]]) {
                    seen[e[0]] = true;
                    parent[e[0]] = v;
                    parentEdge[e[0]] = e[1];
                    order[len++] = e[0];
                }
            }
        }
        int[] odd = new int[n]; // 1 if the subtree needs an odd number of flips
        for (int i = 0; i < n; i++) {
            odd[i] = start.charAt(i) != target.charAt(i) ? 1 : 0;
        }
        List<Integer> used = new ArrayList<>();
        for (int i = n - 1; i > 0; i--) { // children before parents
            int v = order[i];
            if (odd[v] == 1) {
                used.add(parentEdge[v]); // the edge above v must fix the odd one out
                odd[parent[v]] ^= 1;
            }
        }
        if (odd[0] == 1) {
            return List.of(-1); // an odd total can never be fixed
        }
        Collections.sort(used);
        return used;
    }
}
