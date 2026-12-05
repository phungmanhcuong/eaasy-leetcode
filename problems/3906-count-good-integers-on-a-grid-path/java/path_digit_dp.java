class Solution {
    private boolean[] onPath;
    private int[] digits;
    private long[][] memo;

    public long countGoodIntegersOnPath(long l, long r, String directions) {
        onPath = new boolean[16];
        int row = 0;
        int col = 0;
        onPath[0] = true;
        for (char c : directions.toCharArray()) {
            if (c == 'D') {
                row++;
            } else {
                col++;
            }
            onPath[row * 4 + col] = true; // row-major position of the cell
        }
        return upTo(r) - upTo(l - 1);
    }

    /** Good numbers from 0 to x (as 16-digit strings with leading zeros). */
    private long upTo(long x) {
        if (x < 0) {
            return 0;
        }
        String s = String.format("%016d", x);
        digits = new int[16];
        for (int i = 0; i < 16; i++) {
            digits[i] = s.charAt(i) - '0';
        }
        memo = new long[16][10];
        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }
        return go(0, 0, true);
    }

    /** pos: next digit; last: the last digit seen on the path; tight: still equal to x so far. */
    private long go(int pos, int last, boolean tight) {
        if (pos == 16) {
            return 1;
        }
        if (!tight && memo[pos][last] != -1) {
            return memo[pos][last];
        }
        int limit = tight ? digits[pos] : 9;
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            if (onPath[pos] && d < last) {
                continue; // the path digits must not go down
            }
            total += go(pos + 1, onPath[pos] ? d : last, tight && d == limit);
        }
        if (!tight) {
            memo[pos][last] = total;
        }
        return total;
    }
}
