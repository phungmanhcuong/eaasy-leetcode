class Solution {
    public boolean isBoomerang(int[][] points) {
        int ax = points[1][0] - points[0][0];
        int ay = points[1][1] - points[0][1];
        int bx = points[2][0] - points[0][0];
        int by = points[2][1] - points[0][1];
        return ax * by - ay * bx != 0; // zero: the vectors are parallel (or one of them is the zero vector)
    }
}
