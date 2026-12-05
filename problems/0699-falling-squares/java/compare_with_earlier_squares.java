class Solution {
    public List<Integer> fallingSquares(int[][] positions) {
        int n = positions.length;
        int[] top = new int[n]; // height of the top side of each square after it lands
        List<Integer> res = new ArrayList<>();
        int best = 0;
        for (int i = 0; i < n; i++) {
            int left = positions[i][0];
            int right = left + positions[i][1]; // the square covers [left, right)
            int base = 0;
            for (int j = 0; j < i; j++) {
                int l = positions[j][0];
                int r = l + positions[j][1];
                if (l < right && left < r) { // the open intervals overlap: it may rest on square j
                    base = Math.max(base, top[j]);
                }
            }
            top[i] = base + positions[i][1];
            best = Math.max(best, top[i]);
            res.add(best);
        }
        return res;
    }
}
