class Solution {
    public int[] numMovesStones(int a, int b, int c) {
        int x = Math.min(a, Math.min(b, c));
        int z = Math.max(a, Math.max(b, c));
        int y = a + b + c - x - z;
        int max = z - x - 2; // every free cell between the ends can be used for one move
        int min;
        if (z - x == 2) {
            min = 0; // already consecutive
        } else if (y - x <= 2 || z - y <= 2) {
            min = 1; // two stones are adjacent, or one cell apart: one move finishes
        } else {
            min = 2; // move each end stone next to the middle one
        }
        return new int[] {min, max};
    }
}
