class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] res = new int[nums.length];
        int k = 0;
        for (int x : nums) {
            if (x < pivot) {
                res[k++] = x; // smaller ones first, in order
            }
        }
        for (int x : nums) {
            if (x == pivot) {
                res[k++] = x;
            }
        }
        for (int x : nums) {
            if (x > pivot) {
                res[k++] = x; // bigger ones last, in order
            }
        }
        return res;
    }
}
