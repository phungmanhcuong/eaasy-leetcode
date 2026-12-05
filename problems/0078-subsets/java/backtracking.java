class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        build(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private void build(int[] nums, int start, List<Integer> cur, List<List<Integer>> res) {
        res.add(new ArrayList<>(cur)); // every partial choice is itself a subset
        for (int i = start; i < nums.length; i++) {
            cur.add(nums[i]);
            build(nums, i + 1, cur, res);
            cur.remove(cur.size() - 1);
        }
    }
}
