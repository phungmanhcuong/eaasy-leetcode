class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> last = new HashMap<>(); // value -> index of its latest occurrence
        for (int i = 0; i < nums.length; i++) {
            Integer prev = last.put(nums[i], i); // put returns the previous index, or null
            if (prev != null && i - prev <= k) {
                return true;
            }
        }
        return false;
    }
}
