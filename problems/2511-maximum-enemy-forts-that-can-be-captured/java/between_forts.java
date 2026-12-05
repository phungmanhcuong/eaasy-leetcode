class Solution {
    public int captureForts(int[] forts) {
        int best = 0;
        int last = -1; // index of the last non-empty position
        for (int i = 0; i < forts.length; i++) {
            if (forts[i] != 0) {
                if (last >= 0 && forts[last] == -forts[i]) { // one is ours (1), the other empty of troops (-1)
                    best = Math.max(best, i - last - 1); // everything between is an enemy fort (0)
                }
                last = i;
            }
        }
        return best;
    }
}
