class Solution {
    public int minimumOperations(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int i = nums.length - 1; i >= 0; i--) {
            if (!seen.add(nums[i])) { // nums[i] appears again later
                return i / 3 + 1; // remove everything up to index i
            }
        }
        return 0; // already all different
    }
}
