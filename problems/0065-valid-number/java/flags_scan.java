class Solution {
    public boolean isNumber(String s) {
        boolean digit = false; // a digit was seen in the current part (base, or exponent)
        boolean dot = false;
        boolean exp = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                digit = true;
            } else if (c == '+' || c == '-') {
                // a sign is legal only at the very start or right after the exponent letter
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (c == '.') {
                if (dot || exp) {
                    return false; // one dot, and none in the exponent
                }
                dot = true;
            } else if (c == 'e' || c == 'E') {
                if (exp || !digit) {
                    return false; // one exponent, and the base needs a digit
                }
                exp = true;
                digit = false; // the exponent needs its own digit
            } else {
                return false;
            }
        }
        return digit;
    }
}
