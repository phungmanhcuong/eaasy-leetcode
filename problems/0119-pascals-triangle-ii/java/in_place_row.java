class Solution {
    public List<Integer> getRow(int rowIndex) {
        Integer[] row = new Integer[rowIndex + 1];
        Arrays.fill(row, 0);
        row[0] = 1; // row 0
        for (int r = 1; r <= rowIndex; r++) {
            for (int c = r; c >= 1; c--) { // right to left: row[c - 1] is still the value from the row above
                row[c] += row[c - 1];
            }
        }
        return Arrays.asList(row);
    }
}
