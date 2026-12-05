class Solution {
    public void moveZeroes(int[] nums) {
        int write = 0; // nums[0..write-1] holds the non-zero values seen so far, in order
        for (int x : nums) {
            if (x != 0) {
                nums[write++] = x;
            }
        }
        while (write < nums.length) {
            nums[write++] = 0; // everything behind the kept values is zero
        }
    }
}
