class Solution {
    public void moveZeroes(int[] nums) {
        int firstZero = 0; // everything before this index is non-zero; nums[firstZero..read-1] are zeros
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) {
                int tmp = nums[firstZero];
                nums[firstZero++] = nums[read];
                nums[read] = tmp;
            }
        }
    }
}
