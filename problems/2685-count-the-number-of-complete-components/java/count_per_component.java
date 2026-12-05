class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[] seen = new boolean[n];
        int complete = 0;
        for (int s = 0; s < n; s++) {
            if (seen[s]) {
                continue;
            }
            int nodes = 0;
            int degrees = 0; // each edge is counted twice, once from each end
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(s);
            seen[s] = true;
            while (!stack.isEmpty()) {
                int v = stack.pop();
                nodes++;
                degrees += adj.get(v).size();
                for (int u : adj.get(v)) {
                    if (!seen[u]) {
                        seen[u] = true;
                        stack.push(u);
                    }
                }
            }
            if (degrees / 2 == nodes * (nodes - 1) / 2) {
                complete++; // every pair is joined
            }
        }
        return complete;
    }
}
