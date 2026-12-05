class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>(r + 1);
            long value = 1; // C(r, 0)
            for (int c = 0; c <= r; c++) {
                row.add((int) value);
                value = value * (r - c) / (c + 1); // C(r, c + 1) = C(r, c) * (r - c) / (c + 1)
            }
            res.add(row);
        }
        return res;
    }
}
