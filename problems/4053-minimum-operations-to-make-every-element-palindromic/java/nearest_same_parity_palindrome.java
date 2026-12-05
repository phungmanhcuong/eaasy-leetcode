class Solution {
    public long minOperations(int[] nums) {
        long total = 0;
        for (int x : nums) {
            total += nearest(x) / 2; // each step moves by 2
        }
        return total;
    }

    /** Distance from x to the closest positive palindrome with the same parity. */
    private long nearest(long x) {
        int len = Long.toString(x).length();
        long best = Long.MAX_VALUE;
        for (int L = Math.max(1, len - 1); L <= len + 1; L++) {
            int half = (L + 1) / 2;
            long low = pow10(half - 1);
            List<Long> prefixes = new ArrayList<>();
            for (int f = 1; f <= 9; f++) {
                prefixes.add(f * low); // the first palindrome starting with digit f
                prefixes.add((f + 1) * low - 1); // the last one
            }
            if (L == len) {
                long h = Long.parseLong(Long.toString(x).substring(0, half));
                for (long d = -2; d <= 2; d++) {
                    prefixes.add(h + d); // palindromes built from x's own first half
                }
            }
            for (long p : prefixes) {
                if (p < low || p >= low * 10) {
                    continue; // wrong number of digits
                }
                long pal = build(p, L);
                if (pal >= 1 && pal % 2 == x % 2) {
                    best = Math.min(best, Math.abs(pal - x));
                }
            }
        }
        return best;
    }

    private long build(long prefix, int L) { // mirror the first half
        String s = Long.toString(prefix);
        StringBuilder sb = new StringBuilder(s);
        String mirror = new StringBuilder(s.substring(0, L / 2)).reverse().toString();
        return Long.parseLong(sb.append(mirror).toString());
    }

    private long pow10(int e) {
        long r = 1;
        for (int i = 0; i < e; i++) {
            r *= 10;
        }
        return r;
    }
}
