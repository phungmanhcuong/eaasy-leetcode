class Solution {
    public int findMinMoves(int[] machines) {
        int n = machines.length;
        int total = 0;
        for (int x : machines) {
            total += x;
        }
        if (total % n != 0) {
            return -1;
        }
        int target = total / n;
        int moves = 0;
        int balance = 0; // surplus of the machines up to here: it must cross the boundary to the right (or come in)
        for (int x : machines) {
            int surplus = x - target;
            balance += surplus;
            // |balance| dresses must cross this boundary, one per move;
            // a machine with a surplus can pass on only one dress per move, whichever way it goes
            moves = Math.max(moves, Math.max(Math.abs(balance), surplus));
        }
        return moves;
    }
}
