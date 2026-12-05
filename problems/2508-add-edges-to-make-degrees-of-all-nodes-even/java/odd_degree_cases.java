class Solution {
    public boolean isPossible(int n, List<List<Integer>> edges) {
        List<Set<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new HashSet<>());
        }
        for (List<Integer> e : edges) {
            adj.get(e.get(0)).add(e.get(1));
            adj.get(e.get(1)).add(e.get(0));
        }
        List<Integer> odd = new ArrayList<>();
        for (int v = 1; v <= n; v++) {
            if (adj.get(v).size() % 2 == 1) {
                odd.add(v);
            }
        }
        if (odd.isEmpty()) {
            return true;
        }
        if (odd.size() == 2) {
            int a = odd.get(0);
            int b = odd.get(1);
            if (!adj.get(a).contains(b)) {
                return true; // join them directly
            }
            for (int c = 1; c <= n; c++) { // or both to a third node
                if (c != a && c != b && !adj.get(c).contains(a) && !adj.get(c).contains(b)) {
                    return true;
                }
            }
            return false;
        }
        if (odd.size() == 4) {
            int a = odd.get(0);
            int b = odd.get(1);
            int c = odd.get(2);
            int d = odd.get(3);
            return free(adj, a, b) && free(adj, c, d) || free(adj, a, c) && free(adj, b, d)
                || free(adj, a, d) && free(adj, b, c); // three ways to pair four nodes
        }
        return false; // two edges fix at most four odd nodes
    }

    private boolean free(List<Set<Integer>> adj, int x, int y) {
        return !adj.get(x).contains(y);
    }
}
