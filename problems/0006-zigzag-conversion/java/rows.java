class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s; // a single row or a single column: nothing moves
        }
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int r = 0; r < numRows; r++) {
            rows[r] = new StringBuilder();
        }
        int row = 0;
        int step = 1; // +1 while going down, -1 while going up
        for (char c : s.toCharArray()) {
            rows[row].append(c);
            if (row == 0) {
                step = 1;
            } else if (row == numRows - 1) {
                step = -1;
            }
            row += step;
        }
        StringBuilder res = new StringBuilder();
        for (StringBuilder r : rows) {
            res.append(r);
        }
        return res.toString();
    }
}
