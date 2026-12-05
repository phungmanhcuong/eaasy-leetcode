class Solution {
    public int maxDistance(String s, int k) {
        String[] goodPairs = {"NE", "NW", "SE", "SW"}; // the two directions we walk towards
        int best = 0;
        for (String good : goodPairs) {
            int g = 0;
            int b = 0;
            for (char c : s.toCharArray()) {
                if (good.indexOf(c) >= 0) {
                    g++;
                } else {
                    b++;
                }
                best = Math.max(best, g - b + 2 * Math.min(k, b)); // each change: bad -> good
            }
        }
        return best;
    }
}
