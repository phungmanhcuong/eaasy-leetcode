class Solution {
    public boolean validDigit(int n, int x) {
        String s = String.valueOf(n);
        char d = (char) ('0' + x);
        return s.indexOf(d) >= 0 && s.charAt(0) != d; // has x, but does not start with it
    }
}
