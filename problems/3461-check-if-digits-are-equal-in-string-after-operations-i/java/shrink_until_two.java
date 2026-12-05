class Solution {
    public boolean hasSameDigits(String s) {
        int[] d = new int[s.length()];
        for (int i = 0; i < d.length; i++) {
            d[i] = s.charAt(i) - '0';
        }
        for (int len = d.length; len > 2; len--) {
            for (int i = 0; i + 1 < len; i++) {
                d[i] = (d[i] + d[i + 1]) % 10; // each new digit: two neighbours added
            }
        }
        return d[0] == d[1];
    }
}
