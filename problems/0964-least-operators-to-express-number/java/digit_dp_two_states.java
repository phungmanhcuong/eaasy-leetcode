class Solution {
    public int leastOpsExpressTarget(int x, int target) {
        // pos: cheapest way to write the digits processed so far exactly
        // neg: cheapest way to write them as "one unit of the next power minus something" (a borrow is pending)
        long pos = 0;
        long neg = 0;
        int k = 0; // index of the current power of x
        int rest = target;
        while (rest > 0) {
            int digit = rest % x;
            rest /= x;
            if (k == 0) {
                pos = 2L * digit; // x / x costs two operators per unit (its sign included)
                neg = 2L * (x - digit);
            } else {
                long nextPos = Math.min(digit * (long) k + pos, (digit + 1) * (long) k + neg);
                long nextNeg = Math.min((x - digit) * (long) k + pos, (x - digit - 1) * (long) k + neg);
                pos = nextPos;
                neg = nextNeg;
            }
            k++;
        }
        // either exact, or one extra x^k (k operators) minus the pending remainder; the leading sign is free
        return (int) (Math.min(pos, k + neg) - 1);
    }
}
