class Solution {
    private final int[][] rects;
    private final long[] prefix; // prefix[i]: number of integer points in rectangles 0..i
    private final Random random = new Random();

    public Solution(int[][] rects) {
        this.rects = rects;
        prefix = new long[rects.length];
        long sum = 0;
        for (int i = 0; i < rects.length; i++) {
            int[] r = rects[i];
            sum += (long) (r[2] - r[0] + 1) * (r[3] - r[1] + 1); // integer points, borders included
            prefix[i] = sum;
        }
    }

    public int[] pick() {
        long target = (long) (random.nextDouble() * prefix[prefix.length - 1]); // index of a point: 0 .. total - 1
        int lo = 0;
        int hi = prefix.length - 1; // first rectangle whose prefix count exceeds target
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (prefix[mid] > target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        int[] r = rects[lo];
        long offset = target - (lo > 0 ? prefix[lo - 1] : 0); // index of the point inside this rectangle
        int width = r[2] - r[0] + 1;
        return new int[] {r[0] + (int) (offset % width), r[1] + (int) (offset / width)};
    }
}
