class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        long width = (long) Math.min(rec1[2], rec2[2]) - Math.max(rec1[0], rec2[0]);
        long height = (long) Math.min(rec1[3], rec2[3]) - Math.max(rec1[1], rec2[1]);
        return width > 0 && height > 0; // the common region has a positive area
    }
}
