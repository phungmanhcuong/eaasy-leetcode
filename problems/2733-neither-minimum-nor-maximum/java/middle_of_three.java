class Solution {
    public int findNonMinOrMax(int[] nums) {
        if (nums.length < 3) {
            return -1;
        }
        int[] three = {nums[0], nums[1], nums[2]};
        Arrays.sort(three);
        return three[1]; // something smaller and something bigger exist
    }
}
