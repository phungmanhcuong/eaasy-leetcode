class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>(rowIndex + 1);
        long value = 1; // C(rowIndex, 0)
        for (int c = 0; c <= rowIndex; c++) {
            row.add((int) value);
            value = value * (rowIndex - c) / (c + 1); // the next coefficient; long: the product can pass 2^31
        }
        return row;
    }
}
