class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length;
        int n = dungeon[0].length;
        // need[c]: health required on ENTERING cell (r, c) to reach the princess alive
        int[] need = new int[n + 1];
        Arrays.fill(need, Integer.MAX_VALUE);
        need[n - 1] = 1; // "after the princess' room" the knight must still have 1 point
        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                int next = Math.min(need[c], need[c + 1]); // the cheaper of going down and going right
                need[c] = Math.max(1, next - dungeon[r][c]); // never below 1, even with a large orb here
            }
        }
        return need[0];
    }
}
