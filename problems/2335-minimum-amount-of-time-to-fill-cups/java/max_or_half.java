class Solution {
    public int fillCups(int[] amount) {
        int total = amount[0] + amount[1] + amount[2];
        int most = Math.max(amount[0], Math.max(amount[1], amount[2]));
        return Math.max(most, (total + 1) / 2); // two cups a second, but never two of the same kind
    }
}
