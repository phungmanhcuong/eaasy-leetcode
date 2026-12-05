class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Map<Integer, Integer> left = new HashMap<>(); // value -> copies not yet placed
        for (int x : nums) {
            left.merge(x, 1, Integer::sum);
        }
        List<List<Integer>> res = new ArrayList<>();
        build(nums.length, left, new ArrayList<>(), res);
        return res;
    }

    private void build(int n, Map<Integer, Integer> left, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == n) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (Map.Entry<Integer, Integer> e : left.entrySet()) { // each distinct value once per position
            if (e.getValue() == 0) {
                continue;
            }
            e.setValue(e.getValue() - 1);
            cur.add(e.getKey());
            build(n, left, cur, res);
            cur.remove(cur.size() - 1);
            e.setValue(e.getValue() + 1);
        }
    }
}
