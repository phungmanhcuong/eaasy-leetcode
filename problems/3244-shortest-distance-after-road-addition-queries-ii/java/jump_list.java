class Solution {
    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        int[] next = new int[n]; // next city on the current shortest route; -1 = skipped
        for (int i = 0; i < n; i++) {
            next[i] = i + 1;
        }
        int dist = n - 1;
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int u = queries[q][0];
            int v = queries[q][1];
            if (next[u] != -1 && next[u] < v) { // u is on the route and the road is a real shortcut
                int x = next[u];
                while (x < v) { // every city strictly between u and v drops off the route
                    int after = next[x];
                    next[x] = -1;
                    dist--;
                    x = after;
                }
                next[u] = v;
            }
            res[q] = dist;
        }
        return res;
    }
}
