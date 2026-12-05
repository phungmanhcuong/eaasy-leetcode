class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int best = 0;
        for (int i = 0; i < n; i++) {
            if (colors[i] != colors[n - 1]) {
                best = Math.max(best, n - 1 - i); // paired with the last house
            }
            if (colors[i] != colors[0]) {
                best = Math.max(best, i); // paired with the first house
            }
        }
        return best;
    }
}
