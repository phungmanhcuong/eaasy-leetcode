class Solution {
    public int minCost(int[] startPos, int[] homePos, int[] rowCosts, int[] colCosts) {
        int cost = 0;
        int r = startPos[0];
        int c = startPos[1];
        while (r != homePos[0]) {
            r += r < homePos[0] ? 1 : -1;
            cost += rowCosts[r]; // paid for every row you move into
        }
        while (c != homePos[1]) {
            c += c < homePos[1] ? 1 : -1;
            cost += colCosts[c]; // paid for every column you move into
        }
        return cost;
    }
}
