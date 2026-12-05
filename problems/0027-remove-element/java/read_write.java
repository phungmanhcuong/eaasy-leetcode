class Solution {
    public int removeElement(int[] nums, int val) {
        int write = 0; // nums[0..write-1] holds the kept values
        for (int x : nums) {
            if (x != val) {
                nums[write++] = x;
            }
        }
        return write;
    }
}
