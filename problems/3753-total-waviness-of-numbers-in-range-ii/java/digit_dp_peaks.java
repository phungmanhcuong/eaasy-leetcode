class Solution {
    private char[] digits;
    private long[][][] memoCount;
    private long[][][] memoWave;

    public long totalWaviness(long num1, long num2) {
        return total(num2) - total(num1 - 1);
    }

    /** Total waviness of all numbers from 1 to x. */
    private long total(long x) {
        if (x < 100) {
            return 0; // fewer than 3 digits
        }
        digits = Long.toString(x).toCharArray();
        int len = digits.length;
        memoCount = new long[len + 1][11][11];
        memoWave = new long[len + 1][11][11];
        for (long[][] a : memoCount) {
            for (long[] b : a) {
                Arrays.fill(b, -1);
            }
        }
        return go(0, 10, 10, true)[1];
    }

    /** {numbers, total waviness} for the remaining places; p1, p2 = last two digits (10 = none yet). */
    private long[] go(int pos, int p1, int p2, boolean tight) {
        if (pos == digits.length) {
            return new long[] {1, 0};
        }
        if (!tight && memoCount[pos][p1][p2] != -1) {
            return new long[] {memoCount[pos][p1][p2], memoWave[pos][p1][p2]};
        }
        int limit = tight ? digits[pos] - '0' : 9;
        long count = 0;
        long wave = 0;
        for (int d = 0; d <= limit; d++) {
            boolean started = p2 != 10 || d != 0; // leading zeros do not count as digits
            int n1 = started ? p2 : 10;
            int n2 = started ? d : 10;
            long[] sub = go(pos + 1, n1, n2, tight && d == limit);
            int here = 0;
            if (p1 != 10 && p2 != 10) { // the digit before d now has both neighbours
                if ((p2 > p1 && p2 > d) || (p2 < p1 && p2 < d)) {
                    here = 1;
                }
            }
            count += sub[0];
            wave += sub[1] + here * sub[0]; // a peak here counts once for every number below
        }
        if (!tight) {
            memoCount[pos][p1][p2] = count;
            memoWave[pos][p1][p2] = wave;
        }
        return new long[] {count, wave};
    }
}
