class Solution {
    private List<List<Integer>> triangle;
    private Integer[][] memo;

    public int minimumTotal(List<List<Integer>> triangle) {
        this.triangle = triangle;
        int n = triangle.size();
        memo = new Integer[n][n];
        return cheapest(0, 0);
    }

    /** Cheapest path from (r, c) down to the last row. */
    private int cheapest(int r, int c) {
        if (r == triangle.size()) {
            return 0;
        }
        if (memo[r][c] == null) {
            memo[r][c] = triangle.get(r).get(c) + Math.min(cheapest(r + 1, c), cheapest(r + 1, c + 1));
        }
        return memo[r][c];
    }
}
