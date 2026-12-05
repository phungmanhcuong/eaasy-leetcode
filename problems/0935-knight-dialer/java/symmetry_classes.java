class Solution {
    public int knightDialer(int n) {
        final long mod = 1_000_000_007;
        if (n == 1) {
            return 10; // key 5 can only be a number of length 1
        }
        // counts PER KEY of each class: corners {1,3,7,9}, sides {4,6}, middles {2,8}, zero {0}
        long corner = 1;
        long side = 1;
        long middle = 1;
        long zero = 1;
        for (int hop = 1; hop < n; hop++) {
            long nextCorner = (side + middle) % mod; // a corner is reached from one side key and one middle key
            long nextSide = (2 * corner + zero) % mod; // a side key from two corners and from zero
            long nextMiddle = 2 * corner % mod; // 2 and 8 from two corners each
            long nextZero = 2 * side % mod; // zero from 4 and 6
            corner = nextCorner;
            side = nextSide;
            middle = nextMiddle;
            zero = nextZero;
        }
        return (int) ((4 * corner + 2 * side + 2 * middle + zero) % mod);
    }
}
