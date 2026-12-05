class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }
        int n = s.length();
        int period = 2 * (numRows - 1); // one trip down and up again
        StringBuilder res = new StringBuilder(n);
        for (int row = 0; row < numRows; row++) {
            for (int base = 0; base + row < n; base += period) {
                res.append(s.charAt(base + row)); // the character on the way down
                int up = base + period - row; // the character of this row on the way up
                if (row != 0 && row != numRows - 1 && up < n) {
                    res.append(s.charAt(up));
                }
            }
        }
        return res.toString();
    }
}
