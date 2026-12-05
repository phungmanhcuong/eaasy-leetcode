class Solution {
    public int hammingDistance(int x, int y) {
        int count = 0;
        for (int bit = 0; bit < 31; bit++) {
            if ((x >> bit & 1) != (y >> bit & 1)) {
                count++;
            }
        }
        return count;
    }
}
