class Solution {
    public int minDeletion(int[] nums) {
        int n = nums.length;
        int deleted = 0;
        for (int i = 0; i + 1 < n; i++) {
            boolean evenPlace = (i - deleted) % 2 == 0; // its index after the deletions so far
            if (evenPlace && nums[i] == nums[i + 1]) {
                deleted++; // it would equal its partner: delete it
            }
        }
        if ((n - deleted) % 2 == 1) {
            deleted++; // the final length must be even
        }
        return deleted;
    }
}
