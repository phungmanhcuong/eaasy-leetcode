class Solution {
    public boolean checkValidCuts(int n, int[][] rectangles) {
        return groups(rectangles, 0) >= 3 || groups(rectangles, 1) >= 3; // x axis or y axis
    }

    /** Number of merged groups after projecting every rectangle onto one axis. */
    private int groups(int[][] rects, int axis) {
        int[][] spans = new int[rects.length][];
        for (int i = 0; i < rects.length; i++) {
            spans[i] = new int[] {rects[i][axis], rects[i][axis + 2]}; // start and end on this axis
        }
        Arrays.sort(spans, (a, b) -> Integer.compare(a[0], b[0]));
        int count = 0;
        int end = Integer.MIN_VALUE;
        for (int[] s : spans) {
            if (s[0] >= end) {
                count++; // a gap (or touching edge): a cut fits here
            }
            end = Math.max(end, s[1]);
        }
        return count;
    }
}
