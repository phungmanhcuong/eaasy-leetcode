class Solution {
    public long minimumMaxValue(int n, int index, int value) {
        if (value == 1) {
            return -1; // 1 shares no factor with anything
        }
        long v = value;
        long p = smallestPrime(v);
        // the longest chain that can end at value (all numbers >= 2, increasing, neighbours sharing a factor)
        long longest = v % 2 == 0 ? v / 2 : (v - p) / 2 + 1; // 2, 4, ..., then value
        if (index + 1L > longest) {
            return -1; // not enough room below value
        }
        long after = (long) n - 1 - index; // numbers still to place after value
        if (after == 0) {
            return v;
        }
        long first = v % 2 == 0 ? v + 2 : v + p; // the smallest next number sharing a factor with value
        return first + 2 * (after - 1); // then even numbers, 2 apart
    }

    private long smallestPrime(long v) {
        for (long d = 2; d * d <= v; d++) {
            if (v % d == 0) {
                return d;
            }
        }
        return v;
    }
}
