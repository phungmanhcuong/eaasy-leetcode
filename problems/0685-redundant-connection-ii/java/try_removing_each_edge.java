class Solution {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        for (int skip = edges.length - 1; skip >= 0; skip--) { // the last removable edge wins
            if (isRootedTree(edges, skip)) {
                return edges[skip];
            }
        }
        return new int[0];
    }

    private boolean isRootedTree(int[][] edges, int skip) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            if (i == skip) {
                continue;
            }
            int u = edges[i][0];
            int v = edges[i][1];
            if (parent[v] != 0) {
                return false; // a node with two parents
            }
            parent[v] = u;
            children.get(u).add(v);
        }
        int rootNode = 0;
        for (int v = 1; v <= n; v++) {
            if (parent[v] == 0) {
                if (rootNode != 0) {
                    return false; // two nodes without a parent
                }
                rootNode = v;
            }
        }
        if (rootNode == 0) {
            return false; // everybody has a parent: a cycle
        }
        int reached = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(rootNode);
        while (!stack.isEmpty()) {
            int u = stack.pop();
            reached++;
            for (int v : children.get(u)) {
                stack.push(v); // every node has one parent, so nothing is pushed twice
            }
        }
        return reached == n;
    }
}
