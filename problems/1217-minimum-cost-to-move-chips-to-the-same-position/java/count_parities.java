class Solution {
    public int minCostToMoveChips(int[] position) {
        int odd = 0;
        for (int p : position) {
            odd += p % 2;
        }
        int even = position.length - odd;
        return Math.min(odd, even); // move the smaller parity class onto the other, one unit step each
    }
}
