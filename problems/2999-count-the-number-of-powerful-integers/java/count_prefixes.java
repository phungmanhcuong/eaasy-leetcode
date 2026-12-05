class Solution {
    public long numberOfPowerfulInt(long start, long finish, int limit, String s) {
        return upTo(finish, limit, s) - upTo(start - 1, limit, s);
    }

    /** Powerful numbers from 1 to x. */
    private long upTo(long x, int limit, String s) {
        String t = Long.toString(x);
        if (t.length() < s.length()) {
            return 0;
        }
        int p = t.length() - s.length(); // how many digits come before s
        long count = 0;
        for (int i = 0; i < p; i++) {
            int d = t.charAt(i) - '0';
            // put a smaller digit here (at most limit); the remaining prefix digits are free
            count += Math.min(d, limit + 1) * pow(limit + 1, p - i - 1);
            if (d > limit) {
                return count; // we cannot copy x's digit here, so nothing more fits
            }
        }
        if (t.substring(p).compareTo(s) >= 0) {
            count++; // the prefix equals x's prefix, and s still fits under x's end
        }
        return count;
    }

    private long pow(long b, int e) {
        long r = 1;
        for (int i = 0; i < e; i++) {
            r *= b;
        }
        return r;
    }
}
