class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int i = 1; i <= n - 2; i++) { // the first number is num[0..i)
            if (i > 1 && num.charAt(0) == '0') {
                break; // a longer first number would have a leading zero
            }
            for (int j = i + 1; j <= n - 1; j++) { // the second number is num[i..j)
                if (j > i + 1 && num.charAt(i) == '0') {
                    break;
                }
                if (follows(num, num.substring(0, i), num.substring(i, j), j)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** With the first two numbers fixed, every later number is forced: check that the string spells them. */
    private boolean follows(String num, String a, String b, int pos) {
        while (pos < num.length()) {
            String sum = add(a, b);
            if (!num.startsWith(sum, pos)) {
                return false;
            }
            pos += sum.length();
            a = b;
            b = sum;
        }
        return true; // at least one sum was matched, because pos started before the end
    }

    /** Adds two non-negative decimal strings (problem 415). */
    private String add(String a, String b) {
        StringBuilder res = new StringBuilder();
        int carry = 0;
        for (int i = a.length() - 1, j = b.length() - 1; i >= 0 || j >= 0 || carry > 0; i--, j--) {
            int s = carry + (i >= 0 ? a.charAt(i) - '0' : 0) + (j >= 0 ? b.charAt(j) - '0' : 0);
            res.append(s % 10);
            carry = s / 10;
        }
        return res.reverse().toString();
    }
}
