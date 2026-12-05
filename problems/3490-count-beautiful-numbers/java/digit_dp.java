class Solution {
    private char[] digits;
    private Map<Long, Long> memo;

    public int beautifulNumbers(int l, int r) {
        return (int) (count(r) - count(l - 1));
    }

    private long count(int x) {
        if (x <= 0) {
            return 0;
        }
        digits = String.valueOf(x).toCharArray();
        memo = new HashMap<>();
        return go(0, 0, 1, true, false);
    }

    /** Beautiful numbers from position pos on, given the digits chosen so far. */
    private long go(int pos, int sum, long prod, boolean tight, boolean started) {
        if (pos == digits.length) {
            return started && prod % sum == 0 ? 1 : 0; // product divisible by sum
        }
        long key = (((long) pos * 100 + sum) * 400_000_000L + prod) * 2 + (started ? 1 : 0);
        if (!tight && memo.containsKey(key)) {
            return memo.get(key);
        }
        int limit = tight ? digits[pos] - '0' : 9;
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            boolean nowStarted = started || d > 0;
            total += go(pos + 1, sum + d, nowStarted ? prod * d : 1, tight && d == limit, nowStarted);
        }
        if (!tight) {
            memo.put(key, total);
        }
        return total;
    }
}
