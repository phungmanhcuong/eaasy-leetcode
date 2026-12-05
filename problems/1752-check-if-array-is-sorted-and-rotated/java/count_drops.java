class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        int drops = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] > nums[(i + 1) % n]) { // compare with the next number, wrapping around
                drops++;
            }
        }
        return drops <= 1;
    }
}
