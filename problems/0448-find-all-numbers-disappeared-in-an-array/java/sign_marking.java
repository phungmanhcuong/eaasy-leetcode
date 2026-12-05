class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int v = Math.abs(nums[i]); // the value originally stored here
            if (nums[v - 1] > 0) {
                nums[v - 1] = -nums[v - 1]; // mark: value v is present
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                res.add(i + 1); // nobody pointed at this cell: i + 1 is missing
            } else {
                nums[i] = -nums[i]; // restore the input
            }
        }
        return res;
    }
}
