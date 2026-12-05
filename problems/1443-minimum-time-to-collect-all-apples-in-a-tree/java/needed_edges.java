class Solution {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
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
        boolean[] needed = new boolean[n]; // the subtree of v holds an apple
        int time = 0;
        for (int i = n - 1; i > 0; i--) { // children before parents; skip the root
            int v = order[i];
            needed[v] |= hasApple.get(v);
            if (needed[v]) {
                time += 2; // walk down to v and back up
                needed[parent[v]] = true;
            }
        }
        return time;
    }
}
