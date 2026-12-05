class Solution {
    public int searchInsert(int[] nums, int target) {
        int i = Arrays.binarySearch(nums, target);
        // not found: the method returns -(insertion point) - 1
        return i >= 0 ? i : -i - 1;
    }
}
