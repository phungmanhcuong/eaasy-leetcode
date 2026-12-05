class Solution {
    public String decodeCiphertext(String encodedText, int rows) {
        int cols = encodedText.length() / rows;
        StringBuilder sb = new StringBuilder();
        for (int start = 0; start < cols; start++) { // one diagonal per column of the top row
            for (int r = 0, c = start; r < rows && c < cols; r++, c++) {
                sb.append(encodedText.charAt(r * cols + c)); // cell (r, c) of the grid
            }
        }
        int end = sb.length();
        while (end > 0 && sb.charAt(end - 1) == ' ') {
            end--; // the original text has no trailing spaces
        }
        return sb.substring(0, end);
    }
}
