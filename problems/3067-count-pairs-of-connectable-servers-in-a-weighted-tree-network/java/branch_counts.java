class Solution {
    private List<List<int[]>> adj;
    private int speed;

    public int[] countPairsOfConnectableServers(int[][] edges, int signalSpeed) {
        int n = edges.length + 1;
        speed = signalSpeed;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        int[] res = new int[n];
        for (int c = 0; c < n; c++) { // c is the middle server
            int before = 0; // good servers in the branches already seen
            for (int[] e : adj.get(c)) {
                int here = countGood(e[0], c, e[1]); // good servers in this branch
                res[c] += before * here; // one from an earlier branch, one from this one
                before += here;
            }
        }
        return res;
    }

    /** Servers in the branch starting at v (coming from parent) whose distance from the middle is divisible by speed. */
    private int countGood(int v, int parent, int dist) {
        int good = dist % speed == 0 ? 1 : 0;
        Deque<int[]> stack = new ArrayDeque<>(); // {node, parent, distance}
        for (int[] e : adj.get(v)) {
            if (e[0] != parent) {
                stack.push(new int[] {e[0], v, dist + e[1]});
            }
        }
        while (!stack.isEmpty()) {
            int[] cur = stack.pop();
            if (cur[2] % speed == 0) {
                good++;
            }
            for (int[] e : adj.get(cur[0])) {
                if (e[0] != cur[1]) {
                    stack.push(new int[] {e[0], cur[0], cur[2] + e[1]});
                }
            }
        }
        return good;
    }
}
