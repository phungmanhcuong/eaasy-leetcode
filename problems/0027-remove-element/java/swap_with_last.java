class Solution {
    public int removeElement(int[] nums, int val) {
        int i = 0;
        int n = nums.length; // nums[0..n-1] is the part still in play
        while (i < n) {
            if (nums[i] == val) {
                nums[i] = nums[--n]; // pull in the last element; do not advance: it is not checked yet
            } else {
                i++;
            }
        }
        return n;
    }
}
