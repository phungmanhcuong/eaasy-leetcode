class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        build(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }

    private void build(int[] nums, int start, int remaining, List<Integer> cur, List<List<Integer>> res) {
        if (remaining == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = start; i < nums.length && nums[i] <= remaining; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue; // the same value was already tried at this position of the combination
            }
            cur.add(nums[i]);
            build(nums, i + 1, remaining - nums[i], cur, res); // i + 1: each element once
            cur.remove(cur.size() - 1);
        }
    }
}
