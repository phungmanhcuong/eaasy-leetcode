class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for (int[] row : image) {
            int lo = 0;
            int hi = row.length - 1;
            while (lo < hi) {
                if (row[lo] == row[hi]) { // equal bits: swapping does nothing, inverting flips both
                    row[lo] ^= 1;
                    row[hi] ^= 1;
                } // different bits: swap and invert cancel out
                lo++;
                hi--;
            }
            if (lo == hi) {
                row[lo] ^= 1; // the middle bit of an odd row is only inverted
            }
        }
        return image;
    }
}
