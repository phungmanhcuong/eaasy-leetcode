class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int end = 0; // the last index reachable with `jumps` jumps
        int farthest = 0; // the last index reachable with one more jump
        for (int i = 0; i < nums.length - 1; i++) { // the last index needs no jump out of it
            farthest = Math.max(farthest, i + nums[i]);
            if (i == end) { // every index of this level is used: one more jump is needed
                jumps++;
                end = farthest;
            }
        }
        return jumps;
    }
}
