class Solution {
    public int findChampion(int[][] grid) {
        int n = grid.length;
        for (int a = 0; a < n; a++) {
            int wins = 0;
            for (int b = 0; b < n; b++) {
                wins += grid[a][b];
            }
            if (wins == n - 1) {
                return a; // beats every other team
            }
        }
        return -1; // cannot happen: the input always has a champion
    }
}
