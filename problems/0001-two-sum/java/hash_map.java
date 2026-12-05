class Solution {
    public int[] twoSum(int[] nums, int target) {
        // value -> index of the values seen so far
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) {
                return new int[] {j, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0]; // the task promises one answer, so this line is not reached
    }
}
