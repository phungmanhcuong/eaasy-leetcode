class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        // 1. the pivot: the last position whose value is smaller than its right neighbour
        int i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i >= 0) {
            // 2. the smallest value in the tail that is larger than the pivot: the rightmost such one
            int j = n - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }
        // 3. the tail is still falling: reversing it gives its smallest arrangement
        for (int lo = i + 1, hi = n - 1; lo < hi; lo++, hi--) {
            swap(nums, lo, hi);
        }
    }

    private void swap(int[] nums, int a, int b) {
        int tmp = nums[a];
        nums[a] = nums[b];
        nums[b] = tmp;
    }
}
