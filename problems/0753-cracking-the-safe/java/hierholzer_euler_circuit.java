class Solution {
    private final Set<String> used = new HashSet<>(); // edges (passwords) already walked
    private final StringBuilder order = new StringBuilder();
    private int k;

    public String crackSafe(int n, int k) {
        this.k = k;
        String start = "0".repeat(n - 1);
        walk(start);
        return order.append(start).toString(); // the circuit, closed by its starting node
    }

    /** Hierholzer: leave the node by every unused edge; record an edge when backing out of it. */
    private void walk(String node) {
        for (int d = 0; d < k; d++) {
            String edge = node + d; // the password typed when moving along this edge
            if (used.add(edge)) {
                walk(edge.substring(1)); // the next node: the last n - 1 digits
                order.append(d);
            }
        }
    }
}
