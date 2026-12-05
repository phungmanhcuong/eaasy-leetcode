class Solution {
    public long finishTime(int n, int[][] edges, int[] baseTime) {
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            children.get(e[0]).add(e[1]); // e[0] is the parent
        }
        int[] order = new int[n]; // BFS order: parents before children
        int len = 0;
        order[len++] = 0;
        for (int i = 0; i < len; i++) {
            for (int c : children.get(order[i])) {
                order[len++] = c;
            }
        }
        long[] finish = new long[n];
        for (int i = n - 1; i >= 0; i--) { // children before parents
            int v = order[i];
            if (children.get(v).isEmpty()) {
                finish[v] = baseTime[v];
                continue;
            }
            long earliest = Long.MAX_VALUE;
            long latest = Long.MIN_VALUE;
            for (int c : children.get(v)) {
                earliest = Math.min(earliest, finish[c]);
                latest = Math.max(latest, finish[c]);
            }
            finish[v] = latest + (latest - earliest) + baseTime[v];
        }
        return finish[0];
    }
}
