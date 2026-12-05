class Solution {
    public int minimumRecolors(String blocks, int k) {
        int white = 0;
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < blocks.length(); i++) {
            if (blocks.charAt(i) == 'W') {
                white++;
            }
            if (i >= k && blocks.charAt(i - k) == 'W') {
                white--; // this block left the window
            }
            if (i >= k - 1) {
                best = Math.min(best, white); // each white block in the window must be repainted
            }
        }
        return best;
    }
}
