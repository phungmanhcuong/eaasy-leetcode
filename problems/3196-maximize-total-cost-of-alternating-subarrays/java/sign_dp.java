class Solution {
    public long maximumTotalCost(int[] nums) {
        long plus = nums[0]; // best total when the current number is added
        long minus = Long.MIN_VALUE / 2; // best total when it is subtracted (impossible for the first)
        for (int i = 1; i < nums.length; i++) {
            long x = nums[i];
            long newPlus = Math.max(plus, minus) + x; // start a new piece, or continue after a minus
            long newMinus = plus - x; // a minus must follow a plus in the same piece
            plus = newPlus;
            minus = newMinus;
        }
        return Math.max(plus, minus);
    }
}
