class Solution {
    public int[] bestCoordinate(int[][] towers, int radius) {
        int[] best = {0, 0};
        int bestQuality = 0;
        for (int x = 0; x <= 50; x++) { // in increasing order, so ties keep the smallest point
            for (int y = 0; y <= 50; y++) {
                int quality = 0;
                for (int[] t : towers) {
                    double d = Math.sqrt((double) (t[0] - x) * (t[0] - x) + (double) (t[1] - y) * (t[1] - y));
                    if (d <= radius) {
                        quality += (int) (t[2] / (1 + d)); // rounded down
                    }
                }
                if (quality > bestQuality) {
                    bestQuality = quality;
                    best = new int[] {x, y};
                }
            }
        }
        return best;
    }
}
