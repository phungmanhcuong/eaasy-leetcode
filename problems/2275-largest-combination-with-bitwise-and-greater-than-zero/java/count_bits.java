class Solution {
    public int largestCombination(int[] candidates) {
        int best = 0;
        for (int bit = 0; bit < 24; bit++) { // candidates are below 2^24
            int count = 0;
            for (int x : candidates) {
                if ((x >> bit & 1) == 1) {
                    count++; // all of these together keep this bit in their AND
                }
            }
            best = Math.max(best, count);
        }
        return best;
    }
}
