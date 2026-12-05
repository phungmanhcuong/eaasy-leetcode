class Solution {
    public int isWinner(int[] player1, int[] player2) {
        int a = score(player1);
        int b = score(player2);
        return a > b ? 1 : b > a ? 2 : 0;
    }

    private int score(int[] p) {
        int total = 0;
        for (int i = 0; i < p.length; i++) {
            boolean bonus = (i >= 1 && p[i - 1] == 10) || (i >= 2 && p[i - 2] == 10);
            total += bonus ? 2 * p[i] : p[i]; // a strike in the last two turns doubles this one
        }
        return total;
    }
}
