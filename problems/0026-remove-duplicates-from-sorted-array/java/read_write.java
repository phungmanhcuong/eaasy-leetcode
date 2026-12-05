class Solution {
    public int removeDuplicates(int[] nums) {
        int write = 1; // nums[0..write-1] is the result so far; the first value always stays
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write - 1]) {
                nums[write++] = nums[read];
            }
        }
        return write;
    }
}
