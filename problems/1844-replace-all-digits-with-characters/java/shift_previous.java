class Solution {
    public String replaceDigits(String s) {
        char[] c = s.toCharArray();
        for (int i = 1; i < c.length; i += 2) {
            c[i] = (char) (c[i - 1] + (c[i] - '0')); // the letter before, moved forward by the digit
        }
        return new String(c);
    }
}
