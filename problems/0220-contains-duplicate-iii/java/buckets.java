class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        long width = (long) valueDiff + 1; // two values in one bucket differ by at most valueDiff
        Map<Long, Long> bucket = new HashMap<>(); // bucket id -> the one value of the window in that bucket
        for (int i = 0; i < nums.length; i++) {
            long x = nums[i];
            long id = Math.floorDiv(x, width); // floorDiv, so that negative values are numbered correctly
            if (bucket.containsKey(id)) {
                return true; // same bucket: close enough by construction
            }
            Long below = bucket.get(id - 1);
            if (below != null && x - below <= valueDiff) {
                return true;
            }
            Long above = bucket.get(id + 1);
            if (above != null && above - x <= valueDiff) {
                return true;
            }
            bucket.put(id, x);
            if (i >= indexDiff) {
                bucket.remove(Math.floorDiv((long) nums[i - indexDiff], width)); // it leaves the window
            }
        }
        return false;
    }
}
