class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> window = new HashSet<>(); // the values at the last k indices
        for (int i = 0; i < nums.length; i++) {
            if (i > k) {
                window.remove(nums[i - k - 1]); // that index is now more than k behind
            }
            if (!window.add(nums[i])) {
                return true; // the same value occurs within the last k indices
            }
        }
        return false;
    }
}
