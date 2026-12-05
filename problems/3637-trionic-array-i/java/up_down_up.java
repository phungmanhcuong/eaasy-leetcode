class Solution {
    public boolean isTrionic(int[] nums) {
        int n = nums.length;
        int i = 0;
        while (i + 1 < n && nums[i] < nums[i + 1]) {
            i++; // first part: going up
        }
        int p = i;
        while (i + 1 < n && nums[i] > nums[i + 1]) {
            i++; // second part: going down
        }
        int q = i;
        while (i + 1 < n && nums[i] < nums[i + 1]) {
            i++; // third part: going up
        }
        return p > 0 && q > p && i > q && i == n - 1;
    }
}
