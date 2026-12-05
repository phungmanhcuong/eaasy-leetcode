class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] < n && nums[i] != i) { // the value n has no home; leave it where it is
                int home = nums[i];
                nums[i] = nums[home];
                nums[home] = home;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i) {
                return i; // this index did not get its own value
            }
        }
        return n;
    }
}
