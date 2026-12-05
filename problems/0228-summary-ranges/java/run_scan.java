class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < nums.length) {
            int j = i;
            // extend while the next number is exactly one more; written without subtraction to avoid overflow
            while (j + 1 < nums.length && nums[j + 1] == nums[j] + 1 && nums[j] != Integer.MAX_VALUE) {
                j++;
            }
            res.add(i == j ? String.valueOf(nums[i]) : nums[i] + "->" + nums[j]);
            i = j + 1;
        }
        return res;
    }
}
