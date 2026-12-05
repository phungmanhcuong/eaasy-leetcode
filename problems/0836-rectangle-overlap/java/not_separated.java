class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        boolean separated = rec1[2] <= rec2[0] // rec1 is to the left of rec2
                || rec2[2] <= rec1[0] // rec1 is to the right
                || rec1[3] <= rec2[1] // rec1 is below
                || rec2[3] <= rec1[1]; // rec1 is above
        return !separated;
    }
}
