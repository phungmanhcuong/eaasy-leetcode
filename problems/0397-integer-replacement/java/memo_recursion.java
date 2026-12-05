class Solution {
    private final Map<Long, Integer> memo = new HashMap<>();

    public int integerReplacement(int n) {
        return steps(n);
    }

    private int steps(long x) {
        if (x == 1) {
            return 0;
        }
        Integer known = memo.get(x);
        if (known != null) {
            return known;
        }
        int res;
        if (x % 2 == 0) {
            res = 1 + steps(x / 2);
        } else {
            // x - 1 and x + 1 are both even: fold the following halving into the step count
            res = 2 + Math.min(steps((x - 1) / 2), steps((x + 1) / 2));
        }
        memo.put(x, res);
        return res;
    }
}
