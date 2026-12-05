class Solution {
    private final int[][] rects;
    private final Random random = new Random();

    public Solution(int[][] rects) {
        this.rects = rects;
    }

    public int[] pick() {
        int[] chosen = null;
        long seen = 0; // integer points in the rectangles looked at so far
        for (int[] r : rects) {
            long points = (long) (r[2] - r[0] + 1) * (r[3] - r[1] + 1);
            seen += points;
            if ((long) (random.nextDouble() * seen) < points) { // probability points / seen
                chosen = r;
            }
        }
        int x = chosen[0] + random.nextInt(chosen[2] - chosen[0] + 1);
        int y = chosen[1] + random.nextInt(chosen[3] - chosen[1] + 1);
        return new int[] {x, y};
    }
}
