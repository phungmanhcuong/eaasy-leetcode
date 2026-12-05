class Solution {
    public int minPatches(int[] nums, int n) {
        long miss = 1; // every sum in [1, miss) can be formed; miss is the smallest that might not
        int i = 0;
        int patches = 0;
        while (miss <= n) {
            if (i < nums.length && nums[i] <= miss) {
                miss += nums[i++]; // sums [1, miss) plus this number cover [1, miss + nums[i])
            } else {
                miss += miss; // patch with miss itself: the range doubles
                patches++;
            }
        }
        return patches;
    }
}
