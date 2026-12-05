class Solution {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int best = Math.min(rotations(tops[0], tops, bottoms), rotations(bottoms[0], tops, bottoms));
        return best == Integer.MAX_VALUE ? -1 : best;
    }

    /** Fewest rotations that make one whole row equal to `value`, or MAX_VALUE if a domino lacks the value. */
    private int rotations(int value, int[] tops, int[] bottoms) {
        int forTop = 0; // rotations needed so that the top row shows `value` everywhere
        int forBottom = 0;
        for (int i = 0; i < tops.length; i++) {
            if (tops[i] != value && bottoms[i] != value) {
                return Integer.MAX_VALUE;
            }
            if (tops[i] != value) {
                forTop++;
            }
            if (bottoms[i] != value) {
                forBottom++;
            }
        }
        return Math.min(forTop, forBottom);
    }
}
