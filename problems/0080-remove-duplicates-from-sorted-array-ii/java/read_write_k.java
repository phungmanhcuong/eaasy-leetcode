class Solution {
    public int removeDuplicates(int[] nums) {
        int write = 0; // nums[0..write-1] is the result so far
        for (int x : nums) {
            // x would be a third copy exactly when the result already ends with two of it
            if (write < 2 || nums[write - 2] != x) {
                nums[write++] = x;
            }
        }
        return write;
    }
}
