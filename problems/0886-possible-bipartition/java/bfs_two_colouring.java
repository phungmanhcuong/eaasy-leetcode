class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] d : dislikes) {
            adj.get(d[0]).add(d[1]);
            adj.get(d[1]).add(d[0]);
        }
        int[] group = new int[n + 1]; // 0: not assigned; 1 and -1: the two groups
        for (int start = 1; start <= n; start++) {
            if (group[start] != 0) {
                continue;
            }
            group[start] = 1;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(start);
            while (!queue.isEmpty()) {
                int u = queue.poll();
                for (int v : adj.get(u)) {
                    if (group[v] == 0) {
                        group[v] = -group[u]; // someone u dislikes must go to the other group
                        queue.add(v);
                    } else if (group[v] == group[u]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
