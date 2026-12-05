class Solution {
    public boolean checkStraightLine(int[][] coordinates) {
        int dx = coordinates[1][0] - coordinates[0][0]; // direction of the line through the first two points
        int dy = coordinates[1][1] - coordinates[0][1];
        for (int i = 2; i < coordinates.length; i++) {
            int ex = coordinates[i][0] - coordinates[0][0];
            int ey = coordinates[i][1] - coordinates[0][1];
            if (dx * ey - dy * ex != 0) {
                return false; // the two vectors are not parallel
            }
        }
        return true;
    }
}
