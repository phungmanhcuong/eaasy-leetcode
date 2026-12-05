class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int last = -k - 1; // as if a 1 were far enough to the left
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                if (i - last - 1 < k) {
                    return false; // fewer than k zeros between this 1 and the previous one
                }
                last = i;
            }
        }
        return true;
    }
}
