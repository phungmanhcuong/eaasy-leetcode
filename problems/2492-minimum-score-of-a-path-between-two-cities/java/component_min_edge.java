class Solution {
    public int minScore(int n, int[][] roads) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] r : roads) {
            adj.get(r[0]).add(new int[] {r[1], r[2]});
            adj.get(r[1]).add(new int[] {r[0], r[2]});
        }
        boolean[] seen = new boolean[n + 1];
        seen[1] = true;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        int best = Integer.MAX_VALUE;
        while (!queue.isEmpty()) {
            for (int[] e : adj.get(queue.poll())) {
                best = Math.min(best, e[1]); // every road reachable from city 1 can be used
                if (!seen[e[0]]) {
                    seen[e[0]] = true;
                    queue.add(e[0]);
                }
            }
        }
        return best;
    }
}
