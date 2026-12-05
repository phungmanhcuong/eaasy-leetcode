class Solution {
    public int sortPermutation(int[] nums) {
        int k = -1; // all bits set: nothing misplaced yet
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i) {
                k &= nums[i]; // every misplaced number must contain k
            }
        }
        return k == -1 ? 0 : k;
    }
}
