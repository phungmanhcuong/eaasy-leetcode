class Solution {
    public int removeDuplicates(int[] nums) {
        int write = 0;
        int run = 0; // length of the current run of equal values in the input
        for (int read = 0; read < nums.length; read++) {
            run = (read > 0 && nums[read] == nums[read - 1]) ? run + 1 : 1;
            if (run <= 2) {
                nums[write++] = nums[read];
            }
        }
        return write;
    }
}
