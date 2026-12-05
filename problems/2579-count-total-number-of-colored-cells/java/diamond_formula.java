class Solution {
    public long coloredCells(int n) {
        return 2L * n * (n - 1) + 1; // the centre plus 4 new cells per ring, ring k adding 4k
    }
}
