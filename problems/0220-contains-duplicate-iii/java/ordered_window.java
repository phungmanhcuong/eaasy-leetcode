class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> window = new TreeSet<>(); // the values at the last indexDiff indices, in sorted order
        for (int i = 0; i < nums.length; i++) {
            long x = nums[i];
            Long near = window.ceiling(x - valueDiff); // the smallest value that is not too far below x
            if (near != null && near <= x + valueDiff) {
                return true; // and it is not too far above either
            }
            window.add(x);
            if (i >= indexDiff) {
                window.remove((long) nums[i - indexDiff]); // no duplicates can be in the window here
            }
        }
        return false;
    }
}
