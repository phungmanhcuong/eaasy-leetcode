class Solution {
    public int countGoodRectangles(int[][] rectangles) {
        int best = 0;
        int count = 0;
        for (int[] r : rectangles) {
            int side = Math.min(r[0], r[1]); // the biggest square that fits
            if (side > best) {
                best = side;
                count = 1;
            } else if (side == best) {
                count++;
            }
        }
        return count;
    }
}
