class Solution {
    public int minMoves(int target, int maxDoubles) {
        int moves = 0;
        while (target > 1 && maxDoubles > 0) {
            if (target % 2 == 1) {
                target--; // an odd number can only come from +1
            } else {
                target /= 2; // halving saves the most steps when the number is biggest
                maxDoubles--;
            }
            moves++;
        }
        return moves + (target - 1); // no doubles left: count down one by one
    }
}
