class Solution {
    public int[] maximumBobPoints(int numArrows, int[] aliceArrows) {
        int bestScore = -1;
        int bestMask = 0;
        for (int mask = 0; mask < (1 << 12); mask++) { // the sections Bob wins
            int arrows = 0;
            int score = 0;
            for (int k = 0; k < 12; k++) {
                if ((mask >> k & 1) == 1) {
                    arrows += aliceArrows[k] + 1; // one more than Alice
                    score += k;
                }
            }
            if (arrows <= numArrows && score > bestScore) {
                bestScore = score;
                bestMask = mask;
            }
        }
        int[] bob = new int[12];
        int used = 0;
        for (int k = 0; k < 12; k++) {
            if ((bestMask >> k & 1) == 1) {
                bob[k] = aliceArrows[k] + 1;
                used += bob[k];
            }
        }
        bob[0] += numArrows - used; // the leftover arrows must go somewhere
        return bob;
    }
}
