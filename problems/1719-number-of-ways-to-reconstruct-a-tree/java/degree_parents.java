class Solution {
    public int checkWays(int[][] pairs) {
        Map<Integer, Set<Integer>> adj = new HashMap<>(); // node -> every node it must be ancestor-related to
        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new HashSet<>()).add(p[1]);
            adj.computeIfAbsent(p[1], k -> new HashSet<>()).add(p[0]);
        }
        List<Integer> nodes = new ArrayList<>(adj.keySet());
        nodes.sort((a, b) -> adj.get(b).size() - adj.get(a).size()); // most connected first
        int n = nodes.size();
        if (adj.get(nodes.get(0)).size() != n - 1) {
            return 0; // the root must be an ancestor of everyone
        }
        int ways = 1;
        for (int i = 1; i < n; i++) {
            int x = nodes.get(i);
            int dx = adj.get(x).size();
            int parent = -1;
            int parentDegree = Integer.MAX_VALUE;
            for (int y : adj.get(x)) { // the parent: the neighbour with the smallest degree >= x's
                int dy = adj.get(y).size();
                if (dy >= dx && dy < parentDegree) {
                    parent = y;
                    parentDegree = dy;
                }
            }
            if (parent == -1) {
                return 0;
            }
            for (int y : adj.get(x)) { // everyone related to x must also be related to its parent
                if (y != parent && !adj.get(parent).contains(y)) {
                    return 0;
                }
            }
            if (parentDegree == dx) {
                ways = 2; // parent and child have the same relations: they could swap places
            }
        }
        return ways;
    }
}
