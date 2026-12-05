class Solution {
    public long maxSum(int[][] grid, int[] limits, int k) {
        List<Integer> pool = new ArrayList<>();
        for (int i = 0; i < grid.length; i++) {
            int[] row = grid[i].clone();
            Arrays.sort(row);
            for (int t = 0; t < limits[i]; t++) {
                pool.add(row[row.length - 1 - t]); // this row's largest numbers
            }
        }
        pool.sort(Collections.reverseOrder());
        long sum = 0;
        for (int t = 0; t < k; t++) {
            sum += pool.get(t);
        }
        return sum;
    }
}
