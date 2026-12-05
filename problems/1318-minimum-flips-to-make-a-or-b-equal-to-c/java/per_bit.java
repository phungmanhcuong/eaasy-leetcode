class Solution {
    public int minFlips(int a, int b, int c) {
        int flips = 0;
        for (int i = 0; i < 31; i++) {
            int x = a >> i & 1;
            int y = b >> i & 1;
            int z = c >> i & 1;
            if (z == 1) {
                if (x == 0 && y == 0) {
                    flips++; // turn one of them on
                }
            } else {
                flips += x + y; // every 1 must be turned off
            }
        }
        return flips;
    }
}
