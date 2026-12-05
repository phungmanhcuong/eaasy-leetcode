class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int v = Math.abs(nums[i]); // the value originally stored here
            if (nums[v - 1] < 0) {
                res.add(v); // index v - 1 was already marked: v has been seen before
            } else {
                nums[v - 1] = -nums[v - 1]; // mark "v has been seen"
            }
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = Math.abs(nums[i]); // restore the input
        }
        return res;
    }
}
