class Solution {
    public int winningPlayerCount(int n, int[][] pick) {
        int[][] count = new int[n][11]; // balls per player and colour
        for (int[] p : pick) {
            count[p[0]][p[1]]++;
        }
        int winners = 0;
        for (int i = 0; i < n; i++) {
            for (int c = 0; c <= 10; c++) {
                if (count[i][c] > i) { // player i needs more than i balls of one colour
                    winners++;
                    break;
                }
            }
        }
        return winners;
    }
}
