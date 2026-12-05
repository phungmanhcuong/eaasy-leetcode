class Solution {
    public int largestAltitude(int[] gain) {
        int height = 0;
        int best = 0; // the start counts too
        for (int g : gain) {
            height += g;
            best = Math.max(best, height);
        }
        return best;
    }
}
