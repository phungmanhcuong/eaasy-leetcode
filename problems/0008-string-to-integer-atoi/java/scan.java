class Solution {
    public int myAtoi(String s) {
        int n = s.length();
        int i = 0;
        while (i < n && s.charAt(i) == ' ') { // 1. leading spaces
            i++;
        }
        boolean negative = false;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) { // 2. one optional sign
            negative = s.charAt(i) == '-';
            i++;
        }
        int res = 0; // built as a non-positive or non-negative magnitude
        while (i < n && Character.isDigit(s.charAt(i))) { // 3. digits
            int digit = s.charAt(i) - '0';
            // 4. would res * 10 + digit pass Integer.MAX_VALUE? then the answer is the limit
            if (res > (Integer.MAX_VALUE - digit) / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            res = res * 10 + digit;
            i++;
        }
        return negative ? -res : res;
    }
}
