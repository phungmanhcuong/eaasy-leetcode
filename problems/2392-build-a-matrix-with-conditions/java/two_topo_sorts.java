class Solution {
    public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {
        int[] row = order(k, rowConditions); // row[v]: the row of number v
        int[] col = order(k, colConditions);
        if (row == null || col == null) {
            return new int[0][0]; // a cycle: the rules contradict each other
        }
        int[][] grid = new int[k][k];
        for (int v = 1; v <= k; v++) {
            grid[row[v]][col[v]] = v;
        }
        return grid;
    }

    /** Position of each number in a topological order of the rules, or null if there is a cycle. */
    private int[] order(int k, int[][] rules) {
        List<List<Integer>> next = new ArrayList<>();
        for (int i = 0; i <= k; i++) {
            next.add(new ArrayList<>());
        }
        int[] indegree = new int[k + 1];
        for (int[] r : rules) {
            next.get(r[0]).add(r[1]);
            indegree[r[1]]++;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int v = 1; v <= k; v++) {
            if (indegree[v] == 0) {
                ready.add(v);
            }
        }
        int[] pos = new int[k + 1];
        int placed = 0;
        while (!ready.isEmpty()) {
            int v = ready.poll();
            pos[v] = placed++;
            for (int u : next.get(v)) {
                if (--indegree[u] == 0) {
                    ready.add(u);
                }
            }
        }
        return placed == k ? pos : null;
    }
}
