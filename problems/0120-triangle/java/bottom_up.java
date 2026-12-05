class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] best = new int[n + 1]; // best[c]: cheapest path from row r, position c down to the base (0 below the base)
        for (int r = n - 1; r >= 0; r--) {
            List<Integer> row = triangle.get(r);
            for (int c = 0; c <= r; c++) { // left to right: best[c + 1] is still the value from the row below
                best[c] = row.get(c) + Math.min(best[c], best[c + 1]);
            }
        }
        return best[0];
    }
}
