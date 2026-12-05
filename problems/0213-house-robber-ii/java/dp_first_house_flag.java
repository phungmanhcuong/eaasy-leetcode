class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }
        // two parallel rows of the DP: "first house robbed" and "first house not robbed"
        int prevWith = 0; // best up to house i - 2, first house robbed
        int curWith = nums[0]; // best up to house i - 1, first house robbed (after house 0)
        int prevWithout = 0;
        int curWithout = 0;
        for (int i = 1; i < n; i++) {
            // with the first house robbed, house 1 and the last house may not be taken
            boolean blocked = i == 1 || i == n - 1;
            int nextWith = blocked ? curWith : Math.max(curWith, prevWith + nums[i]);
            int nextWithout = Math.max(curWithout, prevWithout + nums[i]);
            prevWith = curWith;
            curWith = nextWith;
            prevWithout = curWithout;
            curWithout = nextWithout;
        }
        return Math.max(curWith, curWithout);
    }
}
