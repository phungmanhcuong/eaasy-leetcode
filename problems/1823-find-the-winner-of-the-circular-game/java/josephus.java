class Solution {
    public int findTheWinner(int n, int k) {
        int winner = 0; // the winner's position (from 0) in a circle of 1 friend
        for (int size = 2; size <= n; size++) {
            // after the first removal the circle restarts k places further on
            winner = (winner + k) % size;
        }
        return winner + 1; // friends are numbered from 1
    }
}
