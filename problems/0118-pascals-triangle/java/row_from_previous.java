class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < numRows; r++) {
            List<Integer> row = new ArrayList<>(r + 1);
            for (int c = 0; c <= r; c++) {
                if (c == 0 || c == r) {
                    row.add(1); // the two edges
                } else {
                    List<Integer> above = res.get(r - 1);
                    row.add(above.get(c - 1) + above.get(c)); // the two numbers above
                }
            }
            res.add(row);
        }
        return res;
    }
}
