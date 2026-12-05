class Solution {
    public int closestMeetingNode(int[] edges, int node1, int node2) {
        int[] d1 = walk(edges, node1);
        int[] d2 = walk(edges, node2);
        int best = -1;
        int bestDist = Integer.MAX_VALUE;
        for (int v = 0; v < edges.length; v++) { // increasing v: ties keep the smaller index
            if (d1[v] >= 0 && d2[v] >= 0 && Math.max(d1[v], d2[v]) < bestDist) {
                bestDist = Math.max(d1[v], d2[v]);
                best = v;
            }
        }
        return best;
    }

    private int[] walk(int[] edges, int start) {
        int[] dist = new int[edges.length];
        Arrays.fill(dist, -1);
        for (int v = start, d = 0; v != -1 && dist[v] == -1; v = edges[v], d++) { // stop at a dead end or a loop
            dist[v] = d;
        }
        return dist;
    }
}
