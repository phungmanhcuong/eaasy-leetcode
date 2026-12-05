class Solution {
    public long rob(int[] nums, int[] colors) {
        long take = nums[0]; // best total with the current house robbed
        long skip = 0; // best total with it left alone
        for (int i = 1; i < nums.length; i++) {
            long afterTake = colors[i] != colors[i - 1] ? take : Long.MIN_VALUE / 2; // same colours cannot both be robbed
            long newTake = nums[i] + Math.max(skip, afterTake);
            skip = Math.max(skip, take);
            take = newTake;
        }
        return Math.max(take, skip);
    }
}
