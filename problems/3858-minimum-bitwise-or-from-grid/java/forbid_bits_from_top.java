class Solution {
    public int minimumOR(int[][] grid) {
        int banned = 0;
        for (int bit = 16; bit >= 0; bit--) {
            int tryBan = banned | (1 << bit);
            boolean ok = true;
            for (int[] row : grid) {
                boolean found = false;
                for (int v : row) {
                    if ((v & tryBan) == 0) { // this number avoids every banned bit
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                banned = tryBan; // this bit can stay out of the answer
            }
        }
        return ((1 << 17) - 1) & ~banned; // the bits that could not be avoided
    }
}
