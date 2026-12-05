class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length - 1;
        int res = 0;
        for (int bit = 0; (1 << bit) <= n; bit++) {
            int inArray = 0; // numbers of the array with this bit set
            int inRange = 0; // numbers of 1..n with this bit set
            for (int i = 0; i <= n; i++) {
                if ((nums[i] >> bit & 1) == 1) {
                    inArray++;
                }
                if (i >= 1 && (i >> bit & 1) == 1) {
                    inRange++;
                }
            }
            if (inArray > inRange) {
                res |= 1 << bit; // the extra copies of the duplicate add to this bit
            }
        }
        return res;
    }
}
