class Solution {
    public int minSwaps(int[][] grid) {
        int n = grid.length;
        List<Integer> zeros = new ArrayList<>(); // zeros at the end of each row
        for (int[] row : grid) {
            int z = 0;
            for (int c = n - 1; c >= 0 && row[c] == 0; c--) {
                z++;
            }
            zeros.add(z);
        }
        int swaps = 0;
        for (int i = 0; i < n; i++) {
            int need = n - 1 - i; // row i must be zero after the diagonal
            int j = i;
            while (j < n && zeros.get(j) < need) {
                j++;
            }
            if (j == n) {
                return -1; // no row below can go here
            }
            swaps += j - i; // move row j up to position i, one neighbour swap at a time
            zeros.add(i, zeros.remove(j));
        }
        return swaps;
    }
}
