class Solution {
    public int[] countSubTrees(int n, int[][] edges, String labels) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) { // edges have no fixed direction
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        int[] order = new int[n];
        int size = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        parent[0] = 0;
        while (!stack.isEmpty()) { // parents before children
            int v = stack.pop();
            order[size++] = v;
            for (int u : adj.get(v)) {
                if (parent[u] == -1) {
                    parent[u] = v;
                    stack.push(u);
                }
            }
        }
        int[][] count = new int[n][26]; // count[v][c]: nodes with letter c in the subtree of v
        int[] res = new int[n];
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            count[v][labels.charAt(v) - 'a']++;
            res[v] = count[v][labels.charAt(v) - 'a'];
            if (v != 0) {
                for (int c = 0; c < 26; c++) {
                    count[parent[v]][c] += count[v][c]; // pass the counts up
                }
            }
        }
        return res;
    }
}
