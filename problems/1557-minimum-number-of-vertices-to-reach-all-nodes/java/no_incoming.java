class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        boolean[] hasIncoming = new boolean[n];
        for (List<Integer> e : edges) {
            hasIncoming[e.get(1)] = true;
        }
        List<Integer> res = new ArrayList<>();
        for (int v = 0; v < n; v++) {
            if (!hasIncoming[v]) {
                res.add(v); // nothing leads here, so it must be a starting point
            }
        }
        return res;
    }
}
