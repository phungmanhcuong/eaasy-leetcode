class Solution {
    public int findKthLargest(int[] nums, int k) {
        Random random = new Random();
        int target = nums.length - k; // index of the answer in ascending order
        int lo = 0;
        int hi = nums.length - 1;
        while (true) {
            int pivot = nums[lo + random.nextInt(hi - lo + 1)];
            // three-way partition of nums[lo..hi]: < pivot | == pivot | > pivot
            int lt = lo;
            int i = lo;
            int gt = hi;
            while (i <= gt) {
                if (nums[i] < pivot) {
                    swap(nums, lt++, i++);
                } else if (nums[i] > pivot) {
                    swap(nums, i, gt--);
                } else {
                    i++;
                }
            }
            if (target < lt) {
                hi = lt - 1; // the answer is among the smaller values
            } else if (target > gt) {
                lo = gt + 1; // the answer is among the larger values
            } else {
                return pivot; // the answer equals the pivot
            }
        }
    }

    private void swap(int[] nums, int a, int b) {
        int tmp = nums[a];
        nums[a] = nums[b];
        nums[b] = tmp;
    }
}
