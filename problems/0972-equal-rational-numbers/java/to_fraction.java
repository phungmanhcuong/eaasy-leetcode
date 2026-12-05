class Solution {
    public boolean isRationalEqual(String s, String t) {
        long[] a = toFraction(s);
        long[] b = toFraction(t);
        return a[0] == b[0] && a[1] == b[1]; // both are in lowest terms
    }

    /** The exact value as {numerator, denominator} in lowest terms. */
    private long[] toFraction(String s) {
        int dot = s.indexOf('.');
        int paren = s.indexOf('(');
        String integer = dot < 0 ? s : s.substring(0, dot);
        String nonRepeating = dot < 0 ? "" : s.substring(dot + 1, paren < 0 ? s.length() : paren);
        String repeating = paren < 0 ? "" : s.substring(paren + 1, s.length() - 1);
        long pow = 1; // 10^(length of the non-repeating part)
        for (int i = 0; i < nonRepeating.length(); i++) {
            pow *= 10;
        }
        // integer + nonRepeating / pow
        long num = Long.parseLong(integer) * pow + (nonRepeating.isEmpty() ? 0 : Long.parseLong(nonRepeating));
        long den = pow;
        if (!repeating.isEmpty()) {
            long nines = 1; // 10^(length of the block) - 1
            for (int i = 0; i < repeating.length(); i++) {
                nines *= 10;
            }
            nines -= 1;
            // + repeating / (pow * nines): the block as a geometric series
            num = num * nines + Long.parseLong(repeating);
            den = den * nines;
        }
        long g = gcd(num, den);
        return new long[] {num / g, den / g};
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
