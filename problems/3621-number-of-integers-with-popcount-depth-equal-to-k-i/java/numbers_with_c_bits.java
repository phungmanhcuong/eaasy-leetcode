class Solution {
    public long popcountDepth(long n, int k) {
        if (k == 0) {
            return 1; // only the number 1
        }
        long[][] choose = new long[65][65];
        for (int i = 0; i <= 64; i++) {
            choose[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                choose[i][j] = choose[i - 1][j - 1] + choose[i - 1][j];
            }
        }
        long total = 0;
        for (int c = 1; c <= 64; c++) {
            if (depth(c) == k - 1) {
                total += countWithBits(n, c, choose);
            }
        }
        if (k == 1) {
            total -= 1; // 1 has one set bit but depth 0
        }
        return total;
    }

    private int depth(long x) {
        int d = 0;
        while (x != 1) {
            x = Long.bitCount(x);
            d++;
        }
        return d;
    }

    /** Numbers from 1 to n with exactly c set bits. */
    private long countWithBits(long n, int c, long[][] choose) {
        long count = 0;
        int used = 0;
        for (int b = 62; b >= 0; b--) {
            if ((n >> b & 1) == 1) {
                if (c - used >= 0 && c - used <= b) {
                    count += choose[b][c - used]; // put 0 here, then any c - used bits below
                }
                used++;
            }
        }
        if (Long.bitCount(n) == c) {
            count++; // n itself
        }
        return count;
    }
}
