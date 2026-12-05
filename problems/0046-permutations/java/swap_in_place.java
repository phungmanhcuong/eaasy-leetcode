class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        build(nums, 0, res);
        return res;
    }

    /** nums[0..pos-1] is fixed; every value of nums[pos..] takes position pos in turn. */
    private void build(int[] nums, int pos, List<List<Integer>> res) {
        if (pos == nums.length) {
            List<Integer> copy = new ArrayList<>();
            for (int x : nums) {
                copy.add(x);
            }
            res.add(copy);
            return;
        }
        for (int i = pos; i < nums.length; i++) {
            swap(nums, pos, i);
            build(nums, pos + 1, res);
            swap(nums, pos, i); // undo, so the next choice starts from the same arrangement
        }
    }

    private void swap(int[] nums, int a, int b) {
        int tmp = nums[a];
        nums[a] = nums[b];
        nums[b] = tmp;
    }
}
