class Solution {
    public long[] earliestActivationTimes(int n, int[][] edges, int[] requiredSignals) {
        List<List<long[]>> out = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            out.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            out.get(e[0]).add(new long[] {e[1], e[2]});
        }
        long[] ans = new long[n];
        Arrays.fill(ans, -1);
        int[] got = new int[n]; // signals received so far
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0])); // {arrival time, node}
        ans[0] = 0;
        for (long[] e : out.get(0)) {
            pq.add(new long[] {e[1], e[0]});
        }
        while (!pq.isEmpty()) {
            long[] ev = pq.poll();
            int v = (int) ev[1];
            if (ans[v] >= 0) {
                continue; // already on
            }
            if (++got[v] == requiredSignals[v]) { // enough distinct neighbours now
                ans[v] = ev[0];
                for (long[] e : out.get(v)) {
                    pq.add(new long[] {ev[0] + e[1], e[0]});
                }
            }
        }
        return ans;
    }
}
