class Solution {
    public int partitionDisjoint(int[] nums) {
        int leftMax = nums[0]; // maximum of the left part as currently fixed
        int seenMax = nums[0]; // maximum of everything scanned so far
        int cut = 0; // last index of the left part
        for (int i = 1; i < nums.length; i++) {
            seenMax = Math.max(seenMax, nums[i]);
            if (nums[i] < leftMax) {
                cut = i; // this element must belong to the left part: extend it up to here
                leftMax = seenMax; // everything scanned is now on the left
            }
        }
        return cut + 1;
    }
}
