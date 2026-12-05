class Solution {
    public double nthPersonGetsNthSeat(int n) {
        return n == 1 ? 1.0 : 0.5; // by symmetry between seat 1 and seat n
    }
}
