class Solution {
    public int superEggDrop(int k, int n) {
        // floors[e]: the largest number of floors that can be resolved with e eggs and the moves made so far
        long[] floors = new long[k + 1];
        int moves = 0;
        while (floors[k] < n) {
            moves++;
            for (int e = k; e >= 1; e--) {
                // one drop: if it breaks, e - 1 eggs handle the floors below; if not, e eggs handle those above
                floors[e] = floors[e] + floors[e - 1] + 1;
            }
        }
        return moves;
    }
}
