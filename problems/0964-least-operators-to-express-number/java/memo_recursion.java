class Solution {
    private final Map<Long, Long> memo = new HashMap<>();
    private int x;

    public int leastOpsExpressTarget(int x, int target) {
        this.x = x;
        return (int) (solve(0, target) - 1); // the first term needs no leading operator
    }

    /** Cheapest way (counting one sign per term) to write value * x^power using powers x^power and higher. */
    private long solve(int power, long value) {
        if (value == 0) {
            return 0;
        }
        long unit = power == 0 ? 2 : power; // operators of one term +-x^power, its sign included
        if (value == 1) {
            return unit;
        }
        if (power > 40) {
            return Long.MAX_VALUE / 4;
        }
        long key = value * 64 + power;
        Long cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        long quotient = value / x;
        long digit = value % x;
        long down = digit * unit + solve(power + 1, quotient); // add `digit` copies of x^power
        long up = (x - digit) * unit + solve(power + 1, quotient + 1); // overshoot and subtract the difference
        long res = Math.min(down, up);
        memo.put(key, res);
        return res;
    }
}
