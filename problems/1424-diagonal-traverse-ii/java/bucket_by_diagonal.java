class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        List<List<Integer>> diagonals = new ArrayList<>(); // diagonals.get(d): elements with row + col = d
        int total = 0;
        for (int r = nums.size() - 1; r >= 0; r--) { // bottom row first: lower rows come first on a diagonal
            List<Integer> row = nums.get(r);
            for (int c = 0; c < row.size(); c++) {
                while (diagonals.size() <= r + c) {
                    diagonals.add(new ArrayList<>());
                }
                diagonals.get(r + c).add(row.get(c));
                total++;
            }
        }
        int[] res = new int[total];
        int i = 0;
        for (List<Integer> d : diagonals) {
            for (int x : d) {
                res[i++] = x;
            }
        }
        return res;
    }
}
