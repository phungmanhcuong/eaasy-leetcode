class Solution {
    public long countFancy(long l, long r) {
        return upTo(r) - upTo(l - 1);
    }

    /** Fancy numbers from 1 to n. */
    private long upTo(long n) {
        if (n <= 0) {
            return 0;
        }
        long[] bySum = sumCounts(n); // bySum[s] = numbers in [0, n] with digit sum s
        long total = 0;
        for (int s = 1; s < bySum.length; s++) {
            if (good(s)) {
                total += bySum[s]; // the digit sum is good
            }
        }
        for (long g : goodNumbers()) {
            if (g >= 1 && g <= n && !good(digitSum(g))) {
                total++; // good itself, not already counted
            }
        }
        return total;
    }

    private long[] sumCounts(long n) {
        char[] d = Long.toString(n).toCharArray();
        long[] ways = new long[9 * d.length + 1]; // prefixes already below n's prefix, by digit sum
        int tightSum = 0;
        for (char ch : d) {
            int c = ch - '0';
            long[] next = new long[ways.length];
            for (int s = 0; s < ways.length; s++) {
                if (ways[s] == 0) {
                    continue;
                }
                for (int x = 0; x <= 9 && s + x < next.length; x++) {
                    next[s + x] += ways[s];
                }
            }
            for (int x = 0; x < c; x++) {
                next[tightSum + x]++; // leave n's prefix here with a smaller digit
            }
            tightSum += c;
            ways = next;
        }
        ways[tightSum]++; // n itself
        return ways;
    }

    private List<Long> goodNumbers() {
        List<Long> res = new ArrayList<>();
        for (int mask = 1; mask < 1 << 10; mask++) {
            long inc = 0;
            long dec = 0;
            for (int x = 0; x <= 9; x++) {
                if ((mask >> x & 1) == 1) {
                    inc = inc * 10 + x; // digits in increasing order
                }
            }
            for (int x = 9; x >= 0; x--) {
                if ((mask >> x & 1) == 1) {
                    dec = dec * 10 + x; // digits in decreasing order
                }
            }
            if ((mask & 1) == 0) {
                res.add(inc); // no 0 among the digits: the increasing order has no leading zero
            }
            if (Long.bitCount(mask) > 1) {
                res.add(dec); // single digits are already in the list
            }
        }
        return res;
    }

    private boolean good(long v) {
        String s = Long.toString(v);
        boolean inc = true;
        boolean dec = true;
        for (int i = 1; i < s.length(); i++) {
            inc &= s.charAt(i) > s.charAt(i - 1);
            dec &= s.charAt(i) < s.charAt(i - 1);
        }
        return inc || dec;
    }

    private int digitSum(long v) {
        int s = 0;
        for (; v > 0; v /= 10) {
            s += v % 10;
        }
        return s;
    }
}
