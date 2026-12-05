class Solution {
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int m = connections.size();
        // adjacency as arrays: for each vertex the list of (neighbour, edge id)
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] nextEdge = new int[2 * m];
        int[] target = new int[2 * m];
        for (int e = 0; e < m; e++) {
            int a = connections.get(e).get(0);
            int b = connections.get(e).get(1);
            target[2 * e] = b;
            nextEdge[2 * e] = head[a];
            head[a] = 2 * e;
            target[2 * e + 1] = a;
            nextEdge[2 * e + 1] = head[b];
            head[b] = 2 * e + 1;
        }
        int[] disc = new int[n]; // discovery time, 0 = not visited
        int[] low = new int[n]; // earliest discovery time reachable using at most one back edge
        int[] cursor = head.clone(); // next half-edge to examine at each vertex
        int[] stack = new int[n];
        int[] viaEdge = new int[n]; // id of the edge used to enter the vertex (-1 for the root)
        List<List<Integer>> bridges = new ArrayList<>();
        int timer = 0;
        int size = 0;
        stack[size++] = 0;
        viaEdge[0] = -1;
        disc[0] = low[0] = ++timer;
        while (size > 0) {
            int u = stack[size - 1];
            int half = cursor[u];
            if (half != -1) {
                cursor[u] = nextEdge[half];
                if (half / 2 == viaEdge[u]) {
                    continue; // do not go back along the edge we came by
                }
                int v = target[half];
                if (disc[v] == 0) {
                    disc[v] = low[v] = ++timer;
                    viaEdge[v] = half / 2;
                    stack[size++] = v;
                } else {
                    low[u] = Math.min(low[u], disc[v]); // a back edge
                }
            } else {
                size--; // u is finished: report to its parent
                if (size > 0) {
                    int p = stack[size - 1];
                    low[p] = Math.min(low[p], low[u]);
                    if (low[u] > disc[p]) {
                        bridges.add(Arrays.asList(p, u)); // nothing below u reaches p or above without this edge
                    }
                }
            }
        }
        return bridges;
    }
}
