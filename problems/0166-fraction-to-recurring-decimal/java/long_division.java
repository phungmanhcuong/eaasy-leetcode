class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) {
            return "0";
        }
        StringBuilder res = new StringBuilder();
        if ((numerator < 0) != (denominator < 0)) {
            res.append('-');
        }
        long num = Math.abs((long) numerator); // widen first: abs of the smallest int does not fit in an int
        long den = Math.abs((long) denominator);
        res.append(num / den);
        long rem = num % den;
        if (rem == 0) {
            return res.toString();
        }
        res.append('.');
        Map<Long, Integer> seenAt = new HashMap<>(); // remainder -> position in res of the digit it produced
        while (rem != 0) {
            Integer start = seenAt.get(rem);
            if (start != null) {
                res.insert(start.intValue(), '('); // the digits from here on repeat for ever
                res.append(')');
                break;
            }
            seenAt.put(rem, res.length());
            rem *= 10; // bring down a zero
            res.append(rem / den);
            rem %= den;
        }
        return res.toString();
    }
}
