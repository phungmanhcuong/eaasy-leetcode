class Solution {
    public void sortColors(int[] nums) {
        // nums[0..low-1] are 0, nums[low..mid-1] are 1, nums[mid..high] unknown, nums[high+1..] are 2
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low++, mid++); // what comes back from `low` is a 1 (or mid itself): safe to pass
            } else if (nums[mid] == 2) {
                swap(nums, mid, high--); // what comes back from `high` is unknown: look at it again
            } else {
                mid++;
            }
        }
    }

    private void swap(int[] nums, int a, int b) {
        int tmp = nums[a];
        nums[a] = nums[b];
        nums[b] = tmp;
    }
}
