class Solution {
    public boolean findSubarrays(int[] nums) {
        Set<Integer> sums = new HashSet<>();
        for (int i = 0; i + 1 < nums.length; i++) {
            if (!sums.add(nums[i] + nums[i + 1])) {
                return true; // seen this sum at another position
            }
        }
        return false;
    }
}
