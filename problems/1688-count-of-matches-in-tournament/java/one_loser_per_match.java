class Solution {
    public int numberOfMatches(int n) {
        return n - 1; // each match knocks out one team; everyone but the winner is knocked out
    }
}
