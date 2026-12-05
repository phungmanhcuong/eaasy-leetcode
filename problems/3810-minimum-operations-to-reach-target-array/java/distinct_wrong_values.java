class Solution {
    public int minOperations(int[] nums, int[] target) {
        Set<Integer> values = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != target[i]) {
                values.add(nums[i]); // this value needs one operation
            }
        }
        return values.size();
    }
}
