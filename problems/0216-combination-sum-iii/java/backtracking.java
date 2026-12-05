class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        build(k, n, 1, new ArrayList<>(), res);
        return res;
    }

    private void build(int left, int remaining, int start, List<Integer> cur, List<List<Integer>> res) {
        if (left == 0) {
            if (remaining == 0) {
                res.add(new ArrayList<>(cur));
            }
            return;
        }
        // d must leave left - 1 larger digits (d <= 10 - left) and must not exceed what remains
        for (int d = start; d <= 10 - left && d <= remaining; d++) {
            cur.add(d);
            build(left - 1, remaining - d, d + 1, cur, res);
            cur.remove(cur.size() - 1);
        }
    }
}
