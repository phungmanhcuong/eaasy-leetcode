class Solution {
    public int atMostNGivenDigitSet(String[] digits, int n) {
        String s = Integer.toString(n);
        int len = s.length();
        int d = digits.length;
        int count = 0;
        int power = 1;
        for (int l = 1; l < len; l++) {
            power *= d;
            count += power; // every number with fewer digits than n is smaller: d^l of each length
        }
        // numbers with the same length as n: walk n's digits from the left while the prefix is equal to n's
        for (int i = 0; i < len; i++) {
            boolean same = false;
            int rest = (int) Math.pow(d, len - 1 - i); // free choices for the remaining positions
            for (String digit : digits) {
                char c = digit.charAt(0);
                if (c < s.charAt(i)) {
                    count += rest; // smaller here: the rest is unrestricted
                } else if (c == s.charAt(i)) {
                    same = true;
                }
            }
            if (!same) {
                return count; // the prefix cannot stay equal to n's
            }
        }
        return count + 1; // n itself is writable
    }
}
