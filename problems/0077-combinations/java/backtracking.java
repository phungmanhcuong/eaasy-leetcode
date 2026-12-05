class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        build(n, k, 1, new ArrayList<>(), res);
        return res;
    }

    private void build(int n, int k, int start, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == k) {
            res.add(new ArrayList<>(cur));
            return;
        }
        int need = k - cur.size();
        // the value chosen here must leave at least need - 1 larger values: v <= n - need + 1
        for (int v = start; v <= n - need + 1; v++) {
            cur.add(v);
            build(n, k, v + 1, cur, res); // only larger values may follow
            cur.remove(cur.size() - 1);
        }
    }
}
