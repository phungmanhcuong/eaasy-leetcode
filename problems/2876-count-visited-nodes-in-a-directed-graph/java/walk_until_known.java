class Solution {
    public int[] countVisitedNodes(List<Integer> edges) {
        int n = edges.size();
        int[] ans = new int[n]; // 0 = not known yet
        int[] posOnPath = new int[n]; // position on the current walk, or -1
        Arrays.fill(posOnPath, -1);
        for (int start = 0; start < n; start++) {
            if (ans[start] != 0) {
                continue;
            }
            List<Integer> path = new ArrayList<>();
            int v = start;
            while (ans[v] == 0 && posOnPath[v] == -1) { // walk until a known node or a repeat
                posOnPath[v] = path.size();
                path.add(v);
                v = edges.get(v);
            }
            int end = path.size();
            if (ans[v] == 0) { // we came back to this walk: the nodes from v on form a cycle
                int cycleStart = posOnPath[v];
                int len = end - cycleStart;
                for (int i = cycleStart; i < end; i++) {
                    ans[path.get(i)] = len;
                }
                end = cycleStart;
            }
            for (int i = end - 1; i >= 0; i--) { // the tail: one more than the next node
                int u = path.get(i);
                ans[u] = ans[edges.get(u)] + 1;
            }
            for (int u : path) {
                posOnPath[u] = -1;
            }
        }
        return ans;
    }
}
