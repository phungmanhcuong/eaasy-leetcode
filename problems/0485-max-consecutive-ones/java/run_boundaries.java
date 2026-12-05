class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int best = 0;
        int lastZero = -1; // index of the most recent 0 (the position before the array at the start)
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                lastZero = i;
            } else {
                best = Math.max(best, i - lastZero); // ones from lastZero + 1 to i
            }
        }
        return best;
    }
}
