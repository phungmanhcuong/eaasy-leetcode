class Solution {
    public int maxHeightOfTriangle(int red, int blue) {
        return Math.max(height(red, blue), height(blue, red));
    }

    /** Height when the first row uses colour a, the second colour b, and so on. */
    private int height(int a, int b) {
        int row = 1;
        while (true) {
            if (row % 2 == 1) {
                if (a < row) {
                    return row - 1;
                }
                a -= row;
            } else {
                if (b < row) {
                    return row - 1;
                }
                b -= row;
            }
            row++;
        }
    }
}
