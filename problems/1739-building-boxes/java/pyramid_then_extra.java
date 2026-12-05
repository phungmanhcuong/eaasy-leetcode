class Solution {
    public int minimumBoxes(int n) {
        long total = 0; // boxes in the complete pyramid
        long floor = 0; // its floor boxes
        int h = 0;
        while (true) { // add layer h + 1 while the whole pyramid still fits
            long nextFloor = (long) (h + 1) * (h + 2) / 2; // a triangle of side h + 1
            if (total + nextFloor > n) {
                break;
            }
            h++;
            floor = nextFloor;
            total += nextFloor;
        }
        long left = n - total;
        int extra = 0;
        while (left > 0) { // the j-th extra floor box supports a column of j boxes
            extra++;
            left -= extra;
        }
        return (int) (floor + extra);
    }
}
