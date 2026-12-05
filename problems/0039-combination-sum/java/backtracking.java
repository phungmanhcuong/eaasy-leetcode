class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates); // sorted: once a candidate is too large, all later ones are too
        List<List<Integer>> res = new ArrayList<>();
        build(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }

    private void build(int[] candidates, int start, int remaining, List<Integer> cur, List<List<Integer>> res) {
        if (remaining == 0) {
            res.add(new ArrayList<>(cur)); // copy: cur keeps changing
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= remaining; i++) {
            cur.add(candidates[i]);
            build(candidates, i, remaining - candidates[i], cur, res); // i, not i + 1: the value may repeat
            cur.remove(cur.size() - 1);
        }
    }
}
